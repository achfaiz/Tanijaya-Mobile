package com.example.tanijaya.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tanijaya.R;
import com.example.tanijaya.model.Panen;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PanenAdapter extends RecyclerView.Adapter<PanenAdapter.ViewHolder> {

    private List<Panen> listPanen;
    private OnItemClickListener listener;

    // Interface untuk tombol Edit dan Hapus
    public interface OnItemClickListener {
        void onEdit(Panen panen);
        void onDelete(Panen panen);
    }

    // Constructor
    public PanenAdapter(List<Panen> listPanen, OnItemClickListener listener) {
        this.listPanen = listPanen;
        this.listener = listener;
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvKomoditas, tvTanggal, tvBerat, tvPendapatan;
        ImageButton btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvKomoditas = itemView.findViewById(R.id.tvKomoditas);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvBerat = itemView.findViewById(R.id.tvBerat);
            tvPendapatan = itemView.findViewById(R.id.tvPendapatan);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_panen, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Panen panen = listPanen.get(position);

        holder.tvKomoditas.setText("🌾 " + panen.getKomoditas());

        holder.tvTanggal.setText("📅 " + panen.getTanggal_panen());

        holder.tvBerat.setText("⚖ " + panen.getBerat() + " Kg");

        // Format Rupiah
        try {
            double pendapatan = Double.parseDouble(panen.getPendapatan());

            NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

            holder.tvPendapatan.setText("💰 " + rupiah.format(pendapatan));

        } catch (Exception e) {

            holder.tvPendapatan.setText("💰 Rp " + panen.getPendapatan());

        }

        // Tombol Edit
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(panen);
            }
        });

        // Tombol Hapus
        holder.btnHapus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(panen);
            }
        });

    }

    @Override
    public int getItemCount() {

        if (listPanen == null) {
            return 0;
        }

        return listPanen.size();
    }

}