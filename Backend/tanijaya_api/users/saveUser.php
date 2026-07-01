<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$firebase_uid = $_POST['firebase_uid'] ?? '';
$nama         = $_POST['nama'] ?? '';
$email        = $_POST['email'] ?? '';

if(
    empty($firebase_uid) ||
    empty($nama) ||
    empty($email)
){
    echo json_encode([
        "success" => false,
        "message" => "Data tidak lengkap"
    ]);
    exit;
}

// cek apakah user sudah ada
$cek = mysqli_query(
    $conn,
    "SELECT * FROM users WHERE firebase_uid='$firebase_uid'"
);

if(mysqli_num_rows($cek) > 0){

    echo json_encode([
        "success" => true,
        "message" => "User sudah terdaftar"
    ]);

} else {

    $insert = mysqli_query(
        $conn,
        "INSERT INTO users(firebase_uid,nama,email)
         VALUES('$firebase_uid','$nama','$email')"
    );

    if($insert){

        echo json_encode([
            "success" => true,
            "message" => "User berhasil disimpan"
        ]);

    }else{

        echo json_encode([
            "success" => false,
            "message" => "Gagal menyimpan user"
        ]);

    }
}
?>