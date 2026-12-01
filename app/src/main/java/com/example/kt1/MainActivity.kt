package com.example.kt1

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kt1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val danhSach = mutableListOf<DonHang>()
    private lateinit var adapter: DonHangAdapter

    private var soThuTu = 1
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.edtMaQuay.isEnabled = true

        khoiTaoRecyclerView_2313()

        binding.btnThem.setOnClickListener {
            themDon_2313()
        }
    }

    // Khoi tao RecyclerView
    private fun khoiTaoRecyclerView_2313() {
        adapter = DonHangAdapter(danhSach) { maDon ->
            chonDon_2313(maDon)
        }

        binding.rvDon.layoutManager = LinearLayoutManager(this)
        binding.rvDon.adapter = adapter
    }

    // Them don hang
    private fun themDon_2313() {
        val ten = binding.edtTenKhach.text.toString()
            .chuanHoaTen_2313()

        val soLuong = binding.edtSoLuong.text.toString()
            .trim().toIntOrNull()

        binding.edtTenKhach.error = null
        binding.edtSoLuong.error = null

        // Kiem tra ten
        if (ten.length !in 2..40) {
            binding.edtTenKhach.error = "Tên phải từ 2-40 ký tự"
            return
        }

        // Kiem tra so luong
        if (soLuong == null || soLuong !in 1..9) {
            binding.edtSoLuong.error = "Số ly phải từ 1-9"
            return
        }

        // Tao don hang
        val don = DonHang(
            maDon_2313 = QuyTacDon_2313.taoMaDon_2313(soThuTu),
            tenKhach_2313 = ten,
            soLuong_2313 = soLuong,
            tenVietTat_2313 = ten.tenVietTat_2313(),
            phanLoai_2313 = QuyTacDon_2313.phanLoai_2313(soLuong)
        )

        danhSach.add(don)
        soThuTu++

        adapter.notifyItemInserted(danhSach.lastIndex)

        binding.edtTenKhach.text.clear()
        binding.edtSoLuong.text.clear()
    }

    // Chon don hang
    private fun chonDon_2313(maDon: String) {
        val don = danhSach.find {
            it.maDon_2313 == maDon
        } ?: return

        maDangChon = maDon

        val tien = QuyTacDon_2313.tinhTien_2313(don.soLuong_2313)
        val tienChu = QuyTacDon_2313.dinhDangTien_2313(tien)

        binding.txtDangChon.text =
            "Đang chọn: ${don.maDon_2313} - " +
                    "${don.tenKhach_2313} - " +
                    "${don.soLuong_2313} ly - $tienChu"

        hienChiTiet_2313(maDon)
    }

    // Dialog chi tiet
    private fun hienChiTiet_2313(maDon: String) {
        val don = danhSach.find {
            it.maDon_2313 == maDon
        } ?: return

        val tien = QuyTacDon_2313.tinhTien_2313(don.soLuong_2313)
        val tienChu = QuyTacDon_2313.dinhDangTien_2313(tien)

        val noiDung = """
            Mã đơn: ${don.maDon_2313}
            Tên khách: ${don.tenKhach_2313}
            Số lượng: ${don.soLuong_2313} ly
            Tên viết tắt: ${don.tenVietTat_2313}
            Phân loại: ${don.phanLoai_2313}
            Tiền gốc: $tienChu
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}