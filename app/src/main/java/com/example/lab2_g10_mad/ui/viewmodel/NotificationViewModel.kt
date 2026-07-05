package com.example.lab2_g10_mad.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toUI
import com.example.lab2_g10_mad.data.repository.NotificationRepository
import com.example.lab2_g10_mad.domain.NotificationManager
import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.ui.model.NotificationUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(
    notificationManager: NotificationManager
) : ViewModel() {

    private val _selectedFilter = MutableStateFlow("All Alerts")

    private val _myNotification = notificationManager.getMyNotifications()
    val selectedFilter: StateFlow<String> = _selectedFilter.asStateFlow()

    val filteredNotifications: StateFlow<List<NotificationUI>> = combine(
        _myNotification,
        _selectedFilter
    ) { domainNotifications, filter ->

        val uiNotifications = domainNotifications.map { it.toUI() }

        when (filter) {
            "Remixes" -> uiNotifications.filter { it.type == NotificationType.REMIX }
            "Reviews" -> uiNotifications.filter { it.type == NotificationType.REVIEW }
            "Recommended" -> uiNotifications.filter { it.type == NotificationType.RECOMMENDED }
            else -> uiNotifications
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onFilterSelected(filter: String) {
        _selectedFilter.value = filter
    }
}