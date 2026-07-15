package com.dicoding.exam.optionalexam3

// TODO
fun manipulateString(str: String, int: Int): String {
    val textPart = str.takeWhile { !it.isDigit() }
    val numberPart = str.takeLastWhile { it.isDigit() }

    return if (numberPart.isNotEmpty()) {
        val multiplied = numberPart.toInt() * int
        textPart + multiplied.toString()
    } else {
        str + int.toString()
    }
}
