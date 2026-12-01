package com.example.kt1

object QuyTacDon_2313{
    fun taoMaDon_2313(stt : Int) : String{
        return "D${stt}"
    }

    fun phanLoai_2313(soLuong : Int) : String{
        return when(soLuong){
            in 1..3 -> "Don nho"
            in 4..6 -> "Don vua"
            in 7..9 -> "Don lon"
            else -> "Khong hop le"
        }
    }
    fun tinhTien_2313(soLuong: Int): Int {
        return soLuong * 10000
    }

    fun dinhDangTien_2313(tien: Int): String {
        return String.format(
            java.util.Locale.US,
            "%,d",
            tien
        ).replace(",", ".") + "đ"
    }
}
