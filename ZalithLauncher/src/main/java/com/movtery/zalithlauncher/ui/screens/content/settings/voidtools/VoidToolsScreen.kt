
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val resolutions = listOf(
    "144p", "480p", "720p", "1080p", "1440p", "4K"
)

private val frameRates = listOf(30, 60, 90, 120)

@Composable
fun VoidToolsScreen() {
    val context = LocalContext.current

    var selectedResolution by remember { mutableStateOf("720p") }
    var selectedFps by remember { mutableIntStateOf(30) }
    var recording by remember { mutableStateOf(false) }
    var message by remember {
        mutableStateOf("Screen recorder is not running.")
    }

    val projectionManager = remember {
        context.getSystemService(Context.MEDIA_PROJECTION_SERVICE)
            as MediaProjectionManager
    }

    val capturePermission =
        rememberLauncherForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK &&
                result.data != null
            ) {
                message =
                    "Permission granted. Recording service integration is not installed yet."
            } else {
                message = "Screen recording permission was denied."
            }
        }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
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

                resolutions.forEach { resolution ->
                    OutlinedButton(
                        onClick = {
                            selectedResolution = resolution
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (selectedResolution == resolution)
                                "✓ $resolution"
                            else resolution
                        )
                    }
                }

                Text("Frame rate")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    frameRates.forEach { fps ->
                        OutlinedButton(
                            onClick = {
                                selectedFps = fps
                            }
                        ) {
                            Text(
                                if (selectedFps == fps)
                                    "✓ $fps"
                                else "$fps"
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        capturePermission.launch(
                            projectionManager.createScreenCaptureIntent()
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Request screen recording permission")
                }

                Text(message)
            }
        }

        Text(
            text = "FPS Boost",
            style = MaterialTheme.typography.titleLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Performance settings")

                Text(
                    "Use the launcher's renderer and Minecraft video " +
                    "settings to improve performance. This screen does " +
                    "not overclock your phone or change system limits."
                )

                Text("Device target: Snapdragon 720G")
            }
        }

        Text(
            text = "Recorder status: ${if (recording) "Recording" else "Not recording"}"
        )

        Text(
            text = "Selected: $selectedResolution • ${selectedFps} FPS"
        )
    }
}
