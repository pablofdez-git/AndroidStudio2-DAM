package com.example.dialogfragment;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class ConfirmarBorradoDialogFragment extends DialogFragment {

    private final String motivos [] = {"No uso la app", "Problemas técnicos", "Otra razón"};
    int seleccionado = -1;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new MaterialAlertDialogBuilder(requireContext())
                .setTitle("¿Eliminar Cuenta?")
                .setSingleChoiceItems(motivos, seleccionado, (dialog, posicion) -> {
                    seleccionado = posicion;
                })
                .setPositiveButton(getString(R.string.positivo, (dialog, wich) -> {
                       
                }
    }

    public void MaterialAlertDialogBuilder(){

    }
}
