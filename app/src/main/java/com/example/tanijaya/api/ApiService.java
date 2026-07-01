package com.example.tanijaya.api;

import com.example.tanijaya.response.DashboardResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

import com.example.tanijaya.response.BaseResponse;
import com.example.tanijaya.response.UserResponse;

import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import com.example.tanijaya.response.PanenResponse;

public interface ApiService {
    @FormUrlEncoded
    @POST("users/saveUser.php")
    Call<BaseResponse> saveUser(
            @Field("firebase_uid") String uid,
            @Field("nama") String nama,
            @Field("email") String email
    );

    @GET("users/getUser.php")
    Call<UserResponse> getUser(
            @Query("firebase_uid") String uid
    );

    @GET("panen/dashboard.php")
    Call<DashboardResponse> getDashboard(
            @Query("id_user") int idUser
    );

    @GET("panen/getPanen.php")
    Call<PanenResponse> getPanen(
            @Query("id_user") int idUser
    );

    @FormUrlEncoded
    @POST("panen/deletePanen.php")
    Call<BaseResponse> deletePanen(
            @Field("id_panen") String idPanen
    );

    @FormUrlEncoded
    @POST("panen/insertPanen.php")
    Call<BaseResponse> insertPanen(

            @Field("id_user") String idUser,
            @Field("komoditas") String komoditas,
            @Field("tanggal_panen") String tanggalPanen,
            @Field("berat") String berat,
            @Field("harga_perkg") String hargaPerkg

    );

    @FormUrlEncoded
    @POST("panen/updatePanen.php")
    Call<BaseResponse> updatePanen(

            @Field("id_panen") String idPanen,
            @Field("komoditas") String komoditas,
            @Field("tanggal_panen") String tanggal,
            @Field("berat") String berat,
            @Field("harga_perkg") String harga

    );

    @GET("users/getUserById.php")
    Call<UserResponse> getUserById(
            @Query("id_user") String idUser
    );

}