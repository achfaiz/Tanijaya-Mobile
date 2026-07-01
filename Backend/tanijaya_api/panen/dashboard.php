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
    "SELECT
        COUNT(*) AS total_data,
        COALESCE(SUM(berat),0) AS total_berat,
        COALESCE(SUM(pendapatan),0) AS total_pendapatan
     FROM panen
     WHERE id_user='$id_user'"
);

$data = mysqli_fetch_assoc($query);

echo json_encode([
    "success" => true,
    "total_data" => (int)$data['total_data'],
    "total_berat" => (float)$data['total_berat'],
    "total_pendapatan" => (float)$data['total_pendapatan']
]);