package com.example.lab2_g10_mad.domain

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class MediaResultManager @Inject constructor() {
    /**
     * [extraBufferCapacity = 1] creates a temporary storage slot in memory.
     * This is essential for two reasons:
     * 1. Prevents data loss: It holds the URI if the destination screen is still
     *    inactive in the backstack when the camera sends the result.
     * 2. Non-blocking: Allows the camera to send data instantly via `tryEmit`
     *    and close immediately, without waiting for the receiver to process it.
     */
    private val _mediaResult = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val mediaResult = _mediaResult.asSharedFlow()

    fun dispatchResult(uri: String){
        _mediaResult.tryEmit(uri)
    }
}