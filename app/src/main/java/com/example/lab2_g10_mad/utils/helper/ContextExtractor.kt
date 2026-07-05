package com.example.lab2_g10_mad.utils.helper

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper


// Extension function to get the activity from a context
// is used to double-check that the Google sign in service gets the correct activity
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}