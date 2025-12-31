package br.med.televida.pocagoraio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import br.med.televida.pocagoraio.controller.createVideoCallController
import br.med.televida.pocagoraio.config.AgoraConfig
import br.med.televida.pocagoraio.ui.CallScreen
import br.med.televida.pocagoraio.usecase.VideoCallUseCase
import br.med.televida.pocagoraio.viewmodel.CallViewModel
import kotlinx.coroutines.MainScope

class MainActivity : ComponentActivity() {

    private val scope = MainScope() // CoroutineScope para o controller

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1️⃣ Criar Controller
        val controller = createVideoCallController(
            context = this,
            coroutineScope = scope
        )

        // 2️⃣ Criar UseCase
        val videoCallUseCase = VideoCallUseCase(controller)

        // 3️⃣ Criar ViewModel multiplataforma
        val callViewModel = CallViewModel(videoCallUseCase)

        // 4️⃣ Configuração do Agora (AppID, Token, Canal, UID)
        val agoraConfig = AgoraConfig(
            appId = "9fd3424ea7f34bcfb2b312a12cdf69d7",
            token = null,                // teste rápido, sem token
            channelName = "POC-KMP",
            uid = 0
        )

        // 5️⃣ Inicializar SDK
        controller.initialize(agoraConfig)

        // 6️⃣ Setar UI Compose
        setContent {
            MaterialTheme {
                Surface {
                    CallScreen(viewModel = callViewModel)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Liberar recursos do Agora
        // Chama onCleared do ViewModel
    }
}
