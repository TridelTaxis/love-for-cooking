package com.example.lab2_g10_mad.ui.screens.camera.component


import androidx.camera.core.FocusMeteringAction
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.node.Ref
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlin.math.roundToInt
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

@Composable
fun CameraPreview(
    cameraController: LifecycleCameraController,
    isSaving: Boolean,
    onSwapCamera: () -> Unit,
    modifier: Modifier = Modifier
) {
    var focusPosition by remember { mutableStateOf<androidx.compose.ui.geometry.Offset?>(null) }
    var showFocus by remember { mutableStateOf(false) }
    var focusJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    val coroutineScope = rememberCoroutineScope()

    val previewViewRef = remember { Ref<PreviewView>() }



    Box(
        modifier = modifier.fillMaxSize()
    ) {
        AndroidView(
            factory = { ctx ->
                PreviewView(ctx).apply {
                    implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                    controller = cameraController
                }
            },
            update = { view ->
                previewViewRef.value = view
            },
            modifier = Modifier.fillMaxSize()
        )

        // Overlay per intercettare i tocchi senza interferenze da AndroidView
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(isSaving) {
                    if (isSaving) return@pointerInput

                    detectTapGestures(
                        onDoubleTap = { onSwapCamera() },
                        onTap = { offset ->
                            val factory = previewViewRef.value?.meteringPointFactory
                                ?: return@detectTapGestures

                            val point = factory.createPoint(offset.x, offset.y)
                            val action = FocusMeteringAction.Builder(
                                point,
                                FocusMeteringAction.FLAG_AF
                            )
                                .setAutoCancelDuration(3, TimeUnit.SECONDS)
                                .build()

                            cameraController.cameraControl?.startFocusAndMetering(action)

                            focusPosition = offset
                            showFocus = true

                            focusJob?.cancel()
                            focusJob = coroutineScope.launch {
                                delay(1500)
                                showFocus = false
                            }
                        }
                    )
                }
        )

        AnimatedVisibility(
            visible = showFocus && !isSaving,
            enter = fadeIn(animationSpec = tween(250)),
            exit = fadeOut(animationSpec = tween(250)),
            modifier = Modifier.fillMaxSize()
        ) {
            focusPosition?.let { position ->
                val indicatorSize = 50.dp
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Box(
                        modifier = Modifier
                            .size(indicatorSize)
                            .offset {
                                IntOffset(
                                    x = (position.x - (indicatorSize.toPx() / 2)).roundToInt(),
                                    y = (position.y - (indicatorSize.toPx() / 2)).roundToInt()
                                )
                            }
                            .border(
                                width = 1.5.dp,
                                color = Color(0xFFFFCC00),
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }
        }
    }
}