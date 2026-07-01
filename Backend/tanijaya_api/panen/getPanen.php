<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$id_user = $_GET['id_user'] ?? '';

if(empty($id_user)){
    echo json_encode([
        "success" => false,
        "message" => "ID User tidak ditemukan"
    ]);
    exit;
}

$query = mysqli_query(
    $conn,
    "SELECT * FROM panen
     WHERE id_user='$id_user'
     ORDER BY tanggal_panen DESC"
);

$data = [];

while($row = mysqli_fetch_assoc($query)){
    $data[] = $row;
}

echo json_encode([
    "success" => true,
    "data" => $data
]);