package br.med.televida.pocagoraio.ui

import android.view.SurfaceView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import br.med.televida.pocagoraio.controller.AndroidVideoCallController
import br.med.televida.pocagoraio.domain.CallState
import br.med.televida.pocagoraio.viewmodel.CallViewModel

@Composable
fun CallScreen(
    viewModel: CallViewModel
) {
    val callState by viewModel.callState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when (callState) {

            CallState.Inactive,
            CallState.Ended -> {
                InitialCallContent(
                    onJoinCall = { viewModel.joinCall() }
                )
            }

            CallState.Initializing,
            CallState.Connecting,
            CallState.Reconnecting -> {
                LoadingCallContent()
            }

            CallState.Connected -> {
                VideoCallContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun InitialCallContent(
    onJoinCall: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = onJoinCall) {
            Text("Entrar na Chamada")
        }
    }
}

@Composable
private fun LoadingCallContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Conectando...")
    }
}

@Composable
private fun VideoCallContent(
    viewModel: CallViewModel
) {
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                SurfaceView(context).apply {
                    viewModel.setupLocalVideo(this)
                }
            }
        )

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(onClick = { viewModel.toggleAudio(true) }) {
                Text("Mutar Áudio")
            }

            Button(onClick = { viewModel.toggleVideo(true) }) {
                Text("Mutar Vídeo")
            }

            Button(onClick = { viewModel.leaveCall() }) {
                Text("Sair")
            }
        }
    }
}

