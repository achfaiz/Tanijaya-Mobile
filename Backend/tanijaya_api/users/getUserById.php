<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$id_user = $_GET['id_user'] ?? '';

if(empty($id_user)){
    echo json_encode([
        "success" => false,
        "message" => "ID User kosong"
    ]);
    exit;
}

$query = mysqli_query(
    $conn,
    "SELECT * FROM users WHERE id_user='$id_user'"
);

if(mysqli_num_rows($query) > 0){

    $data = mysqli_fetch_assoc($query);

    echo json_encode([
        "success" => true,
        "data" => [
            "id_user" => $data['id_user'],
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