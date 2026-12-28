package com.lucie.projet_polyhome

data class Device(
    val id: String,
    val type: String,
    val availableCommands: List<String>,
    val opening: Int?,
    val openingMode: Int?,
    val power: Int?
)
