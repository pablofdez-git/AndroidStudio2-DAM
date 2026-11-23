package com.example.ejemploventanapreferente;

import android.os.Bundle;
import android.preference.PreferenceActivity;

public class CargarPreferencias extends PreferenceActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.preferencias);
    }
}

