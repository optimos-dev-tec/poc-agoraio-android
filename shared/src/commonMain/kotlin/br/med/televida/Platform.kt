package br.med.televida

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform