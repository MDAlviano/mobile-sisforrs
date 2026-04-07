package com.alvin.sd_rumahsakit.ui.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.alvin.sd_rumahsakit.R
import com.alvin.sd_rumahsakit.data.model.Kunjungan

class HistoryAdapter(val list: List<Kunjungan>): RecyclerView.Adapter<HistoryAdapter.MyVH>() {
    class MyVH(view: View): RecyclerView.ViewHolder(view) {
        val tvDiagnosa = view.findViewById<TextView>(R.id.tvDiagnosa)
        val tvDateAndPoli = view.findViewById<TextView>(R.id.tvDateAndPoli)
        val tvIdKunjungan = view.findViewById<TextView>(R.id.tvIdKunjungan)
        val tvBiaya = view.findViewById<TextView>(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.vh_history, parent, false)
        return MyVH(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: MyVH, position: Int) {
        val data = list[position]
        holder.tvDiagnosa.text = data.diagnosa
        holder.tvDateAndPoli.text = data.tanggalKunjungan
        holder.tvIdKunjungan.text = data.idKunjungan
        holder.tvBiaya.text = "Rp${data.biaya}"
    }
}