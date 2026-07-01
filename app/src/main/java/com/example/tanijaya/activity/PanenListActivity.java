package com.example.tanijaya.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tanijaya.R;
import com.example.tanijaya.adapter.PanenAdapter;
import com.example.tanijaya.api.ApiClient;
import com.example.tanijaya.api.ApiService;
import com.example.tanijaya.helper.SessionManager;
import com.example.tanijaya.model.Panen;
import com.example.tanijaya.response.BaseResponse;
import com.example.tanijaya.response.PanenResponse;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PanenListActivity extends AppCompatActivity {

    private RecyclerView rvPanen;
    private FloatingActionButton fabTambah;

    private ApiService apiService;
    private SessionManager sessionManager;

    private List<Panen> listPanen;
    private PanenAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panen_list);

        rvPanen = findViewById(R.id.rvPanen);
        fabTambah = findViewById(R.id.fabTambah);

        apiService = ApiClient.getClient().create(ApiService.class);
        sessionManager = new SessionManager(this);

        listPanen = new ArrayList<>();

        adapter = new PanenAdapter(listPanen, new PanenAdapter.OnItemClickListener() {

            @Override
            public void onEdit(Panen panen) {

                Intent intent = new Intent(
                        PanenListActivity.this,
                        FormPanenActivity.class
                );

                intent.putExtra("id_panen", panen.getId_panen());
                intent.putExtra("komoditas", panen.getKomoditas());
                intent.putExtra("tanggal", panen.getTanggal_panen());
                intent.putExtra("berat", panen.getBerat());
                intent.putExtra("harga", panen.getHarga_perkg());

                startActivity(intent);

            }

            @Override
            public void onDelete(Panen panen) {

                new androidx.appcompat.app.AlertDialog.Builder(PanenListActivity.this)
                        .setTitle("Hapus Data")
                        .setMessage("Yakin ingin menghapus data panen ini?")
                        .setPositiveButton("Ya", (dialog, which) -> {

                            hapusPanen(panen.getId_panen());

                        })
                        .setNegativeButton("Batal", null)
                        .show();

            }
        });

        rvPanen.setLayoutManager(new LinearLayoutManager(this));
        rvPanen.setAdapter(adapter);

        fabTambah.setOnClickListener(v -> {

            Intent intent = new Intent(
                    PanenListActivity.this,
                    FormPanenActivity.class
            );

            startActivity(intent);

        });

        loadDataPanen();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDataPanen();
    }

    private void loadDataPanen() {

        String idUser = sessionManager.getUserId();

        if (idUser == null || idUser.isEmpty()) {
            Toast.makeText(this, "Silakan login kembali", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        apiService.getPanen(Integer.parseInt(idUser))
                .enqueue(new Callback<PanenResponse>() {

                    @Override
                    public void onResponse(Call<PanenResponse> call,
                                           Response<PanenResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            listPanen.clear();

                            listPanen.addAll(response.body().getData());

                            adapter.notifyDataSetChanged();

                        } else {

                            Toast.makeText(
                                    PanenListActivity.this,
                                    "Data tidak ditemukan",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<PanenResponse> call, Throwable t) {

                        Toast.makeText(
                                PanenListActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    private void hapusPanen(String idPanen) {

        apiService.deletePanen(idPanen)
                .enqueue(new Callback<BaseResponse>() {

                    @Override
                    public void onResponse(Call<BaseResponse> call,
                                           Response<BaseResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            Toast.makeText(
                                    PanenListActivity.this,
                                    response.body().getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadDataPanen();

                        } else {

                            Toast.makeText(
                                    PanenListActivity.this,
                                    "Gagal menghapus data",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<BaseResponse> call,
                                          Throwable t) {

                        Toast.makeText(
                                PanenListActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }
}