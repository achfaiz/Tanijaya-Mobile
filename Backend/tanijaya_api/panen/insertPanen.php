<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$id_user       = $_POST['id_user'] ?? '';
$komoditas     = $_POST['komoditas'] ?? '';
$tanggal_panen = $_POST['tanggal_panen'] ?? '';
$berat         = $_POST['berat'] ?? '';
$harga_perkg   = $_POST['harga_perkg'] ?? '';

if(
    empty($id_user) ||
    empty($komoditas) ||
    empty($tanggal_panen) ||
    empty($berat) ||
    empty($harga_perkg)
){
    echo json_encode([
        "success" => false,
        "message" => "Data tidak lengkap"
    ]);
    exit;
}

$pendapatan = $berat * $harga_perkg;

$query = mysqli_query(
    $conn,
    "INSERT INTO panen
    (
        id_user,
        komoditas,
        tanggal_panen,
        berat,
        harga_perkg,
        pendapatan
    )
    VALUES
    (
        '$id_user',
        '$komoditas',
        '$tanggal_panen',
        '$berat',
        '$harga_perkg',
        '$pendapatan'
    )"
);

if($query){

    echo json_encode([
        "success" => true,
        "message" => "Data panen berhasil ditambahkan"
    ]);

}else{

    echo json_encode([
        "success" => false,
        "message" => "Gagal menambahkan data"
    ]);

}
?>