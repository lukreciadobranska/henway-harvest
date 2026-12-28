package com.bilqoho9.mumfiv.core.ui

fun formatHarvest(value: Int): String {
    val digits = value.toString()
    if (digits.length <= 3) return digits
    val builder = StringBuilder()
    val lead = digits.length % 3
    if (lead > 0) builder.append(digits, 0, lead)
    var index = lead
    while (index < digits.length) {
        if (builder.isNotEmpty()) builder.append(' ')
        builder.append(digits, index, index + 3)
        index += 3
    }
    return builder.toString()
}
