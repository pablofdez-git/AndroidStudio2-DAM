package com.example.dialogfragment_materialdesing;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

// DialogFragment: el FragmentManager lo conserva al girar la pantalla
public class ConfirmarBorradoDialogFragment extends DialogFragment {

    String[] motivos = {"No uso la app", "Problemas técnicos", "Otra razón"};
    int seleccionado = 0; // posición de la opción marcada

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        // Si se ha girado la pantalla, recuperamos la opción que estaba marcada
        if (savedInstanceState != null) {
            seleccionado = savedInstanceState.getInt("seleccionado");
        }

        return new MaterialAlertDialogBuilder(requireContext())
                .setTitle("¿Eliminar cuenta?")
                // Lista de selección única: guardamos la posición que pulsa
                .setSingleChoiceItems(motivos, seleccionado, (dialog, which) -> seleccionado = which)
                // Eliminar: mete el motivo en un Bundle y lo envía con la clave "keyBorrado"
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    Bundle bundle = new Bundle();
                    bundle.putString("motivo", motivos[seleccionado]);
                    getParentFragmentManager().setFragmentResult("keyBorrado", bundle);
                })
                // Cancelar: solo cierra el diálogo
                .setNegativeButton("Cancelar", null)
                .create();
    }

    // Antes de girar, guardamos la opción marcada
    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("seleccionado", seleccionado);
    }
}