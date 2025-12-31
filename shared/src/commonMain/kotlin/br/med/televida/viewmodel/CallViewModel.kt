package br.med.televida.pocagoraio.viewmodel

import br.med.televida.pocagoraio.domain.CallEvent
import br.med.televida.pocagoraio.domain.CallState
import br.med.televida.pocagoraio.usecase.VideoCallUseCase
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * ViewModel multiplataforma.
 *
 * Responsável apenas por:
 * - Expor estados da chamada
 * - Expor eventos pontuais
 * - Delegar ações ao UseCase
 *
 * NÃO conhece:
 * - Android
 * - SDK Agora
 * - Context
 */
 class CallViewModel(
    private val useCase: VideoCallUseCase
) {

    /**
     * Estado atual da chamada (Inactive, Connecting, Connected, etc.)
     * Observado diretamente pela UI.
     */
    val callState: StateFlow<CallState>
        get() = useCase.controller.callState

    /**
     * Eventos pontuais (usuário entrou, erro, etc.)
     * Ideal para efeitos colaterais na UI.
     */
    val callEvents: SharedFlow<CallEvent>
        get() = useCase.controller.events

    /**
     * Inicia o fluxo de entrada na chamada.
     * A inicialização do SDK deve ter ocorrido antes.
     */
    fun joinCall() {
        println("CallViewModel -> joinCall()")
        useCase.joinCall()
    }

    /**
     * Encerra a chamada.
     */
    fun leaveCall() {
        println("CallViewModel -> leaveCall()")
        useCase.endCall()
    }

    /**
     * Ativa/desativa o áudio local.
     */
    fun toggleAudio(isMuted: Boolean) {
        useCase.muteAudio(isMuted)
    }

    /**
     * Ativa/desativa o vídeo local.
     */
    fun toggleVideo(isMuted: Boolean) {
        useCase.muteVideo(isMuted)
    }

    /**
     * Deve ser chamado quando o ViewModel não for mais necessário.
     * Libera completamente os recursos do SDK.
     */
    fun onCleared() {
        println("CallViewModel -> onCleared()")
        useCase.release()
    }

    fun setupLocalVideo(view: Any) =
        useCase.setupLocalVideo(view)
}
