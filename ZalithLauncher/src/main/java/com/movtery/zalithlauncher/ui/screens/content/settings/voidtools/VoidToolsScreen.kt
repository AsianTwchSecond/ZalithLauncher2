
package com.movtery.zalithlauncher.ui.screens.content.voidtools

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.movtery.zalithlauncher.voidtools.ScreenRecorderService

private data class RecordingResolution(
    val name: String,
    val width: Int,
    val height: Int
)

@Composable
fun VoidToolsScreen() {
    val context = LocalContext.current

    val resolutions = listOf(
        RecordingResolution("480p", 854, 480),
        RecordingResolution("720p", 1280, 720),
        RecordingResolution("1080p", 1920, 1080),
        RecordingResolution("1440p", 2560, 1440),
        RecordingResolution("4K", 3840, 2160)
    )

    var selectedResolution by remember {
        mutableStateOf(resolutions[1])
    }

    val frameRates = listOf(30, 60)

    var selectedFps by remember {
        mutableIntStateOf(30)
    }

    var resolutionMenu by remember {
        mutableStateOf(false)
    }

    var fpsMenu by remember {
        mutableStateOf(false)
    }

    var recording by remember {
        mutableStateOf(false)
    }

    val projectionManager =
        remember(context) {
            context.getSystemService(
                Context.MEDIA_PROJECTION_SERVICE
            ) as MediaProjectionManager
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK &&
                result.data != null
            ) {
                val serviceIntent = Intent(
                    context,
                    ScreenRecorderService::class.java
                ).apply {
                    action = ScreenRecorderService.ACTION_START

                    putExtra(
                        ScreenRecorderService.EXTRA_RESULT_CODE,
                        result.resultCode
                    )

                    putExtra(
                        ScreenRecorderService.EXTRA_RESULT_DATA,
                        result.data
                    )

                    putExtra(
                        ScreenRecorderService.EXTRA_WIDTH,
                        selectedResolution.width
                    )

                    putExtra(
                        ScreenRecorderService.EXTRA_HEIGHT,
                        selectedResolution.height
                    )

                    putExtra(
                        ScreenRecorderService.EXTRA_FPS,
                        selectedFps
                    )
                }

                try {
                    ContextCompat.startForegroundService(
                        context,
                        serviceIntent
                    )
                    recording = true
                } catch (_: Exception) {
                    recording = false
                }
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "VOID TOOLS",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Screen Recorder",
            style = MaterialTheme.typography.titleLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Recording resolution")

                OutlinedButton(
                    onClick = {
                        resolutionMenu = true
                    }
                ) {
                    Text(selectedResolution.name)
                }

                DropdownMenu(
                    expanded = resolutionMenu,
                    onDismissRequest = {
                        resolutionMenu = false
                    }
                ) {
                    resolutions.forEach { resolution ->
                        DropdownMenuItem(
                            text = {
                                Text(resolution.name)
                            },
                            onClick = {
                                selectedResolution = resolution
                                resolutionMenu = false
                            }
                        )
                    }
                }

                Text("Frame rate")

                OutlinedButton(
                    onClick = {
                        fpsMenu = true
                    }
                ) {
                    Text("$selectedFps FPS")
                }

                DropdownMenu(
                    expanded = fpsMenu,
                    onDismissRequest = {
                        fpsMenu = false
                    }
                ) {
                    frameRates.forEach { fps ->
                        DropdownMenuItem(
                            text = {
                                Text("$fps FPS")
                            },
                            onClick = {
                                selectedFps = fps
                                fpsMenu = false
                            }
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                if (!recording) {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            permissionLauncher.launch(
                                projectionManager
                                    .createScreenCaptureIntent()
                            )
                        }
                    ) {
                        Text("START RECORDING")
                    }
                } else {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            val stopIntent = Intent(
                                context,
                                ScreenRecorderService::class.java
                            ).apply {
                                action =
                                    ScreenRecorderService.ACTION_STOP
                            }

                            context.startService(stopIntent)
                            recording = false
                        }
                    ) {
                        Text("STOP RECORDING")
                    }
                }

                Text(
                    text = if (recording) {
                        "Recording service started. Check the notification."
                    } else {
                        "Ready to record."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Text(
            text = "Performance",
            style = MaterialTheme.typography.titleLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Recording tips")

                Text("• 720p is a good starting point.")

                Text("• 30 FPS reduces recording workload.")

                Text("• Higher resolutions may not be supported by your encoder.")

                Text("• Recording requires Android screen-capture permission.")
            }
        }
    }
}
