<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$firebase_uid = $_GET['firebase_uid'] ?? '';

if(empty($firebase_uid)){
    echo json_encode([
        "success" => false,
        "message" => "Firebase UID tidak ditemukan"
    ]);
    exit;
}

$query = mysqli_query(
    $conn,
    "SELECT * FROM users WHERE firebase_uid='$firebase_uid'"
);

if(mysqli_num_rows($query) > 0){

    $data = mysqli_fetch_assoc($query);

    echo json_encode([
        "success" => true,
        "data" => [
            "id_user" => $data['id_user'],
            "firebase_uid" => $data['firebase_uid'],
            "nama" => $data['nama'],
            "email" => $data['email']
        ]
    ]);

}else{

    echo json_encode([
        "success" => false,
        "message" => "User tidak ditemukan"
    ]);

}
?>