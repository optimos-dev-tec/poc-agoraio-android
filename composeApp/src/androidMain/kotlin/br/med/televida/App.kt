package br.med.televida.pocagoraio

import android.content.Context
import androidx.compose.runtime.*
import br.med.televida.pocagoraio.controller.createVideoCallController
import br.med.televida.pocagoraio.ui.CallScreen
import br.med.televida.pocagoraio.usecase.VideoCallUseCase
import br.med.televida.pocagoraio.viewmodel.CallViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel

@Composable
fun App(context: Context) {

    // 1️⃣ Scope do Compose
    val coroutineScope = remember {
        CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    }

    // 2️⃣ Criação do ViewModel (uma única vez)
    val callViewModel = remember {
        val controller = createVideoCallController(
            context = context,
            coroutineScope = coroutineScope
        )

        val useCase = VideoCallUseCase(controller)
        CallViewModel(useCase)
    }

    // 3️⃣ Cleanup correto
    DisposableEffect(Unit) {
        onDispose {
            callViewModel.onCleared()
            coroutineScope.cancel()
        }
    }

    // 4️⃣ UI
    CallScreen(
        viewModel = callViewModel
    )
}
