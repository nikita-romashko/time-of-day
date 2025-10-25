package com.example.timeofday;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class CustomDialogFragment extends DialogFragment {

    @NonNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        return builder
                .setTitle("Вопрос")
                .setMessage("Ты спишь?")
                .setIcon(R.drawable.icons8__24__32)
                .setPositiveButton("Да", (dialog, which) ->
                        getActivity().finishAffinity())
                .setNegativeButton("Нет", (dialog, which) -> {
                    Intent intent = new Intent(getActivity(), MainActivity.class);
                    startActivity(intent);
                })
                .create();
    }
}