package com.example.spinnerviewpersonalizado.dao;

import android.content.Context;

import com.example.spinnerviewpersonalizado.bbdd.DBHelper;

public class UsuarioDAO {

    private final DBHelper dbHelper;

    public UsuarioDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }

    
}
