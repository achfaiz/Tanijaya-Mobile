package com.example.tanijaya.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tanijaya.R;
import com.example.tanijaya.api.ApiClient;
import com.example.tanijaya.api.ApiService;
import com.example.tanijaya.helper.SessionManager;
import com.example.tanijaya.response.BaseResponse;
import com.example.tanijaya.response.UserResponse;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private TextView tvDaftar;
    private MaterialButton btnLogin;

    private FirebaseAuth auth;
    private ApiService apiService;
    private SessionManager sessionManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvDaftar = findViewById(R.id.tvDaftar);

        auth = FirebaseAuth.getInstance();
        apiService = ApiClient.getClient().create(ApiService.class);
        sessionManager = new SessionManager(this);

        btnLogin.setOnClickListener(v -> loginUser());

        tvDaftar.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    )
            );

        });

    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Email wajib diisi");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password wajib diisi");
            etPassword.requestFocus();
            return;
        }

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {


                        FirebaseUser firebaseUser = auth.getCurrentUser();

                        Toast.makeText(
                                this,
                                firebaseUser.getUid(),
                                Toast.LENGTH_LONG
                        ).show();

                        if (firebaseUser != null) {
                            simpanUser(firebaseUser);
                        }

                    } else {

                        Toast.makeText(
                                LoginActivity.this,
                                "Email atau Password salah",
                                Toast.LENGTH_SHORT
                        ).show();

                    }

                });
    }

    private void simpanUser(FirebaseUser firebaseUser) {

        String uid = firebaseUser.getUid();

        String nama = firebaseUser.getDisplayName();
        if (nama == null || nama.isEmpty()) {
            nama = "Petani";
        }

        String email = firebaseUser.getEmail();

        apiService.saveUser(uid, nama, email)
                .enqueue(new Callback<BaseResponse>() {

                    @Override
                    public void onResponse(Call<BaseResponse> call,
                                           Response<BaseResponse> response) {

                        if (response.isSuccessful()) {
                            ambilUser(uid);
                        } else {
                            Toast.makeText(
                                    LoginActivity.this,
                                    "Gagal menyimpan data user",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                    }

                    @Override
                    public void onFailure(Call<BaseResponse> call, Throwable t) {

                        Toast.makeText(
                                LoginActivity.this,
                                "Error : " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    private void ambilUser(String uid) {

        apiService.getUser(uid)
                .enqueue(new Callback<UserResponse>() {

                    @Override
                    public void onResponse(Call<UserResponse> call,
                                           Response<UserResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            String idUser = response.body().getData().getId_user();

                            sessionManager.saveUserId(idUser);

                            Toast.makeText(
                                    LoginActivity.this,
                                    "Selamat Datang",
                                    Toast.LENGTH_SHORT
                            ).show();

                            Intent intent = new Intent(
                                    LoginActivity.this,
                                    DashboardActivity.class
                            );

                            startActivity(intent);
                            finish();

                        } else {

                            Toast.makeText(
                                    LoginActivity.this,
                                    "User tidak ditemukan",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<UserResponse> call,
                                          Throwable t) {

                        Toast.makeText(
                                LoginActivity.this,
                                "Error : " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }
}