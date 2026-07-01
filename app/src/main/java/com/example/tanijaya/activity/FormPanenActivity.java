package com.example.tanijaya.activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tanijaya.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import android.widget.Toast;

import com.example.tanijaya.api.ApiClient;
import com.example.tanijaya.api.ApiService;
import com.example.tanijaya.helper.SessionManager;
import com.example.tanijaya.response.BaseResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormPanenActivity extends AppCompatActivity {

    private TextInputEditText etKomoditas, etTanggal, etBerat, etHarga;
    private MaterialButton btnSimpan;
    private TextView tvPendapatan;
    private ApiService apiService;
    private SessionManager sessionManager;

    private String idPanen = "";
    private boolean isEdit = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_panen);

        etKomoditas = findViewById(R.id.etKomoditas);
        etTanggal = findViewById(R.id.etTanggal);
        etBerat = findViewById(R.id.etBerat);
        etHarga = findViewById(R.id.etHarga);

        btnSimpan = findViewById(R.id.btnSimpan);

        tvPendapatan = findViewById(R.id.tvPendapatan);

        apiService = ApiClient.getClient().create(ApiService.class);

        sessionManager = new SessionManager(this);

        etTanggal.setOnClickListener(v -> showDatePicker());

        btnSimpan.setOnClickListener(v -> {

            if (isEdit) {

                updateData();

            } else {

                simpanPanen();

            }

        });

        Intent intent = getIntent();

        if (intent.hasExtra("id_panen")) {

            isEdit = true;

            idPanen = intent.getStringExtra("id_panen");

            etKomoditas.setText(intent.getStringExtra("komoditas"));
            etTanggal.setText(intent.getStringExtra("tanggal"));
            etBerat.setText(intent.getStringExtra("berat"));
            etHarga.setText(intent.getStringExtra("harga"));

        }

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                hitungPendapatan();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etBerat.addTextChangedListener(watcher);
        etHarga.addTextChangedListener(watcher);
    }

    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        int tahun = calendar.get(Calendar.YEAR);
        int bulan = calendar.get(Calendar.MONTH);
        int hari = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    String tanggal = year + "-" +
                            String.format("%02d", month + 1) + "-" +
                            String.format("%02d", dayOfMonth);

                    etTanggal.setText(tanggal);

                },
                tahun,
                bulan,
                hari
        );

        dialog.show();
    }

    private void hitungPendapatan() {

        String berat = etBerat.getText().toString().trim();
        String harga = etHarga.getText().toString().trim();

        if (berat.isEmpty() || harga.isEmpty()) {

            tvPendapatan.setText("Pendapatan : Rp 0");
            return;

        }

        double b = Double.parseDouble(berat);
        double h = Double.parseDouble(harga);

        double total = b * h;

        tvPendapatan.setText(
                "Pendapatan : Rp " + String.format("%,.0f", total)
        );

    }

    private void simpanPanen() {

        String idUser = sessionManager.getUserId();

        String komoditas = etKomoditas.getText().toString().trim();
        String tanggal = etTanggal.getText().toString().trim();
        String berat = etBerat.getText().toString().trim();
        String harga = etHarga.getText().toString().trim();

        if (komoditas.isEmpty()) {
            etKomoditas.setError("Komoditas wajib diisi");
            etKomoditas.requestFocus();
            return;
        }

        if (tanggal.isEmpty()) {
            etTanggal.setError("Tanggal wajib dipilih");
            return;
        }

        if (berat.isEmpty()) {
            etBerat.setError("Berat wajib diisi");
            etBerat.requestFocus();
            return;
        }

        if (harga.isEmpty()) {
            etHarga.setError("Harga wajib diisi");
            etHarga.requestFocus();
            return;
        }

        apiService.insertPanen(
                idUser,
                komoditas,
                tanggal,
                berat,
                harga
        ).enqueue(new Callback<BaseResponse>() {

            @Override
            public void onResponse(Call<BaseResponse> call,
                                   Response<BaseResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            FormPanenActivity.this,
                            response.body().getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                } else {

                    Toast.makeText(
                            FormPanenActivity.this,
                            "Gagal menyimpan data",
                            Toast.LENGTH_SHORT
                    ).show();

                }

            }

            @Override
            public void onFailure(Call<BaseResponse> call, Throwable t) {

                Toast.makeText(
                        FormPanenActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }
        });

    }

    private void updateData() {

        String komoditas = etKomoditas.getText().toString().trim();
        String tanggal = etTanggal.getText().toString().trim();
        String berat = etBerat.getText().toString().trim();
        String harga = etHarga.getText().toString().trim();

        if (komoditas.isEmpty()) {
            etKomoditas.setError("Komoditas wajib diisi");
            return;
        }

        if (tanggal.isEmpty()) {
            etTanggal.setError("Tanggal wajib dipilih");
            return;
        }

        if (berat.isEmpty()) {
            etBerat.setError("Berat wajib diisi");
            return;
        }

        if (harga.isEmpty()) {
            etHarga.setError("Harga wajib diisi");
            return;
        }

        apiService.updatePanen(
                idPanen,
                komoditas,
                tanggal,
                berat,
                harga
        ).enqueue(new Callback<BaseResponse>() {

            @Override
            public void onResponse(Call<BaseResponse> call,
                                   Response<BaseResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            FormPanenActivity.this,
                            response.body().getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                } else {

                    Toast.makeText(
                            FormPanenActivity.this,
                            "Gagal mengupdate data",
                            Toast.LENGTH_SHORT
                    ).show();

                }

            }

            @Override
            public void onFailure(Call<BaseResponse> call, Throwable t) {

                Toast.makeText(
                        FormPanenActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }
}