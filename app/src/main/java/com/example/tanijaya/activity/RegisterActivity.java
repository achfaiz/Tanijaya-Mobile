package com.example.tanijaya.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tanijaya.R;
import com.example.tanijaya.api.ApiClient;
import com.example.tanijaya.api.ApiService;
import com.example.tanijaya.response.BaseResponse;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNama, etEmail, etPassword, etKonfirmasi;
    private MaterialButton btnDaftar;

    private FirebaseAuth auth;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etKonfirmasi = findViewById(R.id.etKonfirmasi);
        btnDaftar = findViewById(R.id.btnDaftar);

        auth = FirebaseAuth.getInstance();
        apiService = ApiClient.getClient().create(ApiService.class);

        btnDaftar.setOnClickListener(v -> registerUser());

    }

    private void registerUser() {

        String nama = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String konfirmasi = etKonfirmasi.getText().toString().trim();

        if (nama.isEmpty()) {
            etNama.setError("Nama wajib diisi");
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Email wajib diisi");
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password wajib diisi");
            return;
        }

        if (!password.equals(konfirmasi)) {
            etKonfirmasi.setError("Password tidak sama");
            return;
        }

        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser firebaseUser = auth.getCurrentUser();

                        if (firebaseUser != null) {

                            simpanUser(firebaseUser.getUid(), nama, email);

                        }

                    } else {

                        Toast.makeText(
                                RegisterActivity.this,
                                task.getException().getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    private void simpanUser(String uid, String nama, String email) {

        apiService.saveUser(uid, nama, email)
                .enqueue(new Callback<BaseResponse>() {

                    @Override
                    public void onResponse(Call<BaseResponse> call,
                                           Response<BaseResponse> response) {

                        Toast.makeText(
                                RegisterActivity.this,
                                "Registrasi berhasil",
                                Toast.LENGTH_SHORT
                        ).show();

                        startActivity(new Intent(
                                RegisterActivity.this,
                                LoginActivity.class
                        ));

                        finish();

                    }

                    @Override
                    public void onFailure(Call<BaseResponse> call,
                                          Throwable t) {

                        Toast.makeText(
                                RegisterActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}