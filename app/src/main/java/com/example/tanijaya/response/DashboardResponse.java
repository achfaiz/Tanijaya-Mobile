package com.example.tanijaya.response;

public class DashboardResponse {

    private boolean success;
    private int total_data;
    private double total_berat;
    private double total_pendapatan;

    public boolean isSuccess() {
        return success;
    }

    public int getTotal_data() {
        return total_data;
    }

    public double getTotal_berat() {
        return total_berat;
    }

    public double getTotal_pendapatan() {
        return total_pendapatan;
    }
}