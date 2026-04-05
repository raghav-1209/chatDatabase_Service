package com

import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    installStatusPages()
    configResource()
    configRequestValidation()
    configureRouting()
}

