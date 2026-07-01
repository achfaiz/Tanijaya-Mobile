package com.example.tanijaya.response;

import com.example.tanijaya.model.Panen;
import java.util.List;

public class PanenResponse {

    private boolean success;
    private List<Panen> data;

    public boolean isSuccess() {
        return success;
    }

    public List<Panen> getData() {
        return data;
    }
}