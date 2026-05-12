package com.example.nuncal

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

class InfoModalFragment : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return AlertDialog.Builder(requireContext())
            .setTitle("How to use the Excuse Calculator")
            .setMessage("Press the word buttons to build your developer excuse. \n\nPress '=' to finalize it. \nPress 'CLEAR' to start over.\n\nThis app creates creative sentences instead of calculating numbers.")
            .setPositiveButton("Got it") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
    }
}