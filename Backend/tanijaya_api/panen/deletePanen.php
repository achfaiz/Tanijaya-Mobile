<?php

header("Content-Type: application/json");

include "../config/koneksi.php";

$id_panen = $_POST['id_panen'] ?? '';

if(empty($id_panen)){
    
    echo json_encode([
        "success" => false,
        "message" => "ID Panen tidak ditemukan"
    ]);
    
    exit;
}

$query = mysqli_query(
    $conn,
    "DELETE FROM panen WHERE id_panen='$id_panen'"
);

if($query){

    echo json_encode([
        "success" => true,
        "message" => "Data berhasil dihapus"
    ]);

}else{

    echo json_encode([
        "success" => false,
        "message" => "Gagal menghapus data"
    ]);

}
?>