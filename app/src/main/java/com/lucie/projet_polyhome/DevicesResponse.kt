package com.lucie.projet_polyhome

data class DevicesResponse(
    val id: Int,
    val type: String,
    val availableCommands: Array<String>
    val opening: Int,
    val openingMode: Int
)
