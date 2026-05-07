package me.mrurbo.creategoingnuclear.math

fun abs(value: Int): Int {
    return if (value < 0) -value else value
}
fun abs(value: Long): Long {
    return if (value < 0) -value else value
}

fun abs(value: Float): Float {
    return if (value < 0) -value else value
}

fun floor(value: Double): Int {
    val i = value.toInt()
    return if (value + 1e-9 < i) i - 1 else i
}


fun floor(value: Long): Int {
    val i = value.toInt()
    return if (value + 1e-9 < i) i - 1 else i
}

