package com.example.tanijaya.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tanijaya.R;
import com.example.tanijaya.api.ApiClient;
import com.example.tanijaya.api.ApiService;
import com.example.tanijaya.helper.SessionManager;
import com.example.tanijaya.response.DashboardResponse;
import com.example.tanijaya.response.UserResponse;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvNama;
    private TextView tvTotalData;
    private TextView tvTotalBerat;
    private TextView tvPendapatan;

    private MaterialButton btnDataPanen;
    private MaterialButton btnLogout;

    private ApiService apiService;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Inisialisasi API dan Session
        apiService = ApiClient.getClient().create(ApiService.class);
        sessionManager = new SessionManager(this);

        // Inisialisasi Komponen
        tvNama = findViewById(R.id.tvNama);
        tvTotalData = findViewById(R.id.tvTotalData);
        tvTotalBerat = findViewById(R.id.tvTotalBerat);
        tvPendapatan = findViewById(R.id.tvPendapatan);

        btnDataPanen = findViewById(R.id.btnDataPanen);
        btnLogout = findViewById(R.id.btnLogout);



        // Ambil ID User dari Session
        String idUser = sessionManager.getUserId();

        if (!idUser.isEmpty()) {

            loadDashboard(Integer.parseInt(idUser));
            loadUser(idUser);

        } else {

            Toast.makeText(this, "Session tidak ditemukan", Toast.LENGTH_SHORT).show();

        }

        // Tombol Data Panen
        btnDataPanen.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, PanenListActivity.class);
            startActivity(intent);
        });

        // Tombol Logout
        btnLogout.setOnClickListener(v -> {

            FirebaseAuth.getInstance().signOut();
            sessionManager.clear();

            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();

        });
    }

    private void loadDashboard(int idUser) {

        apiService.getDashboard(idUser).enqueue(new Callback<DashboardResponse>() {

            @Override
            public void onResponse(Call<DashboardResponse> call,
                                   Response<DashboardResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    DashboardResponse dashboard = response.body();

                    tvTotalData.setText(
                            String.valueOf(dashboard.getTotal_data())
                    );

                    tvTotalBerat.setText(
                            dashboard.getTotal_berat() + " Kg"
                    );

                    tvPendapatan.setText(
                            "Rp " + String.format("%,.0f", dashboard.getTotal_pendapatan())
                    );

                } else {

                    Toast.makeText(
                            DashboardActivity.this,
                            "Gagal mengambil data dashboard",
                            Toast.LENGTH_SHORT
                    ).show();

                }

            }

            @Override
            public void onFailure(Call<DashboardResponse> call, Throwable t) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Error : " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }

    private void loadUser(String idUser) {

        apiService.getUserById(idUser)
                .enqueue(new Callback<UserResponse>() {

                    @Override
                    public void onResponse(Call<UserResponse> call,
                                           Response<UserResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            tvNama.setText(
                                    "Selamat Datang, " +
                                            response.body().getData().getNama()
                            );

                        }

                    }

                    @Override
                    public void onFailure(Call<UserResponse> call, Throwable t) {

                        Toast.makeText(
                                DashboardActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();

                    }

                });

    }
}