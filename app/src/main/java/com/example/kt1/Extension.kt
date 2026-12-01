package com.example.kt1

fun String.chuanHoaTen_2313() : String {
    return this.trim()
}

fun String.tenVietTat_2313() : String {
    return this.trim().split("\\s+").filter { it.isNotEmpty() }.joinToString(""){
        it.first().uppercase()
    }
}