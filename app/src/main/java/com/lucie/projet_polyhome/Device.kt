package com.lucie.projet_polyhome

data class Device(
    val id: Int,
    val type: String,
    val availableCommands: Array<String>,
    val opening: Int?,
    val openingMode: Int?,
    val power: Int?
)
