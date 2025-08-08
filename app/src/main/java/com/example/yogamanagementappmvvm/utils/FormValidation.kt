package com.example.yogamanagementappmvvm.utils

import android.widget.Spinner

object FormValidation {

    fun validateCourseForm(
        dayOfWeek: String,
        time: String,
        type: String,
        price: String,
        description: String
    ): List<String> {
        val errors = mutableListOf<String>()

        if (dayOfWeek.isBlank())
            errors.add("Day of the week is required.")

        if (description.isBlank())
            errors.add("Day of the week is required.")

        if (time.isBlank())
            errors.add("Time of course is required.")

        if (type.isBlank())
            errors.add("Type of course is required.")

        if (price.isBlank() || price.toDoubleOrNull() == null || price.toDouble() <= 0)
            errors.add("Valid price is required.")

        return errors
    }

    fun setSpinnerSelection(spinner: Spinner, value: String?) {
        value ?: return
        for (i in 0 until spinner.count) {
            if (spinner.getItemAtPosition(i).toString().equals(value, ignoreCase = true)) {
                spinner.setSelection(i)
                break
            }
        }
    }
}