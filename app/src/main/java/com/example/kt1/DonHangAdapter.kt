package com.example.kt1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kt1.databinding.ItemDonHangBinding

class DonHangAdapter (
    private val DanhSach : List<DonHang>,
    private val KhiChon : (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonViewHolder>(){

    class DonViewHolder(
        val binding: ItemDonHangBinding
    ): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonViewHolder {
        val binding = ItemDonHangBinding.inflate(LayoutInflater.from(parent.context),parent,false
        )
        return DonViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return DanhSach.size
    }

    override fun onBindViewHolder(holder: DonViewHolder, position: Int) {
        val don = DanhSach[position]

        val tien = QuyTacDon_2313.tinhTien_2313(don.soLuong_2313)

        val tienChu = QuyTacDon_2313.dinhDangTien_2313(tien)

        holder.binding.txtMaTen.text =
            "${don.maDon_2313} - ${don.tenKhach_2313}"

        holder.binding.txtSoLuongTien.text =
            "${don.soLuong_2313} ly - $tienChu"

        holder.binding.txtPhanLoai.text =
            "${don.tenVietTat_2313} - ${don.phanLoai_2313}"

        holder.binding.root.setOnClickListener {

            val viTri = holder.bindingAdapterPosition

            if (viTri != RecyclerView.NO_POSITION) {
                KhiChon(DanhSach[viTri].maDon_2313)
            }
        }
    }
}

