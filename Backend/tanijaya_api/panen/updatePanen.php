<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$id_panen       = $_POST['id_panen'] ?? '';
$komoditas      = $_POST['komoditas'] ?? '';
$tanggal_panen  = $_POST['tanggal_panen'] ?? '';
$berat          = $_POST['berat'] ?? '';
$harga_perkg    = $_POST['harga_perkg'] ?? '';

if(
    empty($id_panen) ||
    empty($komoditas) ||
    empty($tanggal_panen) ||
    empty($berat) ||
    empty($harga_perkg)
){
    echo json_encode([
        "success"=>false,
        "message"=>"Data tidak lengkap"
    ]);
    exit;
}

$pendapatan = $berat * $harga_perkg;

$query = mysqli_query($conn,"
UPDATE panen SET
komoditas='$komoditas',
tanggal_panen='$tanggal_panen',
berat='$berat',
harga_perkg='$harga_perkg',
pendapatan='$pendapatan'
WHERE id_panen='$id_panen'
");

if($query){

    echo json_encode([
        "success"=>true,
        "message"=>"Berhasil diupdate"
    ]);

}else{

    echo json_encode([
        "success"=>false,
        "message"=>"Gagal update"
    ]);

}