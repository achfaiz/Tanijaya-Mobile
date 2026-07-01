package com.example.tanijaya.helper;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "tanijaya_session";

    private final SharedPreferences preferences;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context){

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );

        editor = preferences.edit();

    }

    public void saveUserId(String idUser){

        editor.putString("id_user", idUser);
        editor.apply();

    }

    public String getUserId(){

        return preferences.getString("id_user","");

    }

    public void clear(){

        editor.clear();
        editor.apply();

    }

}