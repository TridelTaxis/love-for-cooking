package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toUI
import com.example.lab2_g10_mad.domain.NotificationManager
import com.example.lab2_g10_mad.ui.model.NotificationUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface NotificationPopupState {
    object Hidden : NotificationPopupState
    data class Single(val notification: NotificationUI) : NotificationPopupState
    data class Summary(
        val count: Int,
        val notificationIds: List<String>
    ) : NotificationPopupState
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val notificationManager: NotificationManager,
) : ViewModel() {
    private val _popupState = MutableStateFlow<NotificationPopupState>(NotificationPopupState.Hidden)
    val popupState: StateFlow<NotificationPopupState> = _popupState.asStateFlow()

    private val _myUndeliveredNotification = notificationManager.getMyUndeliveredNotification()

    // Registro locale per evitare che le notifiche già processate causino re-emissioni distruttive
    private val processedNotificationIds = mutableSetOf<String>()

    init {
        listenToNotifications()
    }

    private fun listenToNotifications() {
        viewModelScope.launch {
            _myUndeliveredNotification.collect { notifications ->

                val newNotifications = notifications.filter { it.id !in processedNotificationIds }

                if (newNotifications.isEmpty()) return@collect

                processedNotificationIds.addAll(newNotifications.map { it.id })

                when {
                    newNotifications.size == 1 -> {
                        val notificationUI = newNotifications.first().toUI()

                        when (val current = _popupState.value) {
                            is NotificationPopupState.Hidden -> {
                                _popupState.value = NotificationPopupState.Single(notificationUI)
                            }
                            is NotificationPopupState.Single -> {
                                _popupState.value = NotificationPopupState.Summary(
                                    count = 2,
                                    notificationIds = listOf(current.notification.id, notificationUI.id)
                                )
                            }
                            is NotificationPopupState.Summary -> {
                                _popupState.value = current.copy(
                                    count = current.count + 1,
                                    notificationIds = current.notificationIds + notificationUI.id
                                )
                            }
                        }

                        notificationManager.setNotificationDelivered(notificationUI.id)
                        Log.d("MainViewModel", "Notification marked as delivered: ${notificationUI.id}")

                    }
                    else -> {
                        _popupState.value = NotificationPopupState.Summary(
                            count = newNotifications.size,
                            notificationIds = newNotifications.map { it.id }
                        )

                        newNotifications.forEach {
                            notificationManager.setNotificationDelivered(it.id)
                            Log.d("MainViewModel", "Notification marked as delivered: ${it.id}")
                        }

                    }
                }
            }
        }
    }

    fun markNotificationsAsRead(notificationIds: List<String>) {
        viewModelScope.launch {
            notificationIds.forEach { id ->
                val success = notificationManager.setNotificationRead(id)
                if (!success) {
                    Log.w("MainViewModel", "Impossibile marcare la notifica $id come letta")
                }
            }

            processedNotificationIds.clear()
            _popupState.value = NotificationPopupState.Hidden
        }
    }

    fun dismissPopup() {
        processedNotificationIds.clear()
        _popupState.value = NotificationPopupState.Hidden
    }
}