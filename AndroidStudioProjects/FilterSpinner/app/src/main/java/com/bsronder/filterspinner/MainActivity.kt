package com.bsronder.filterspinner

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    var spin: Spinner? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        spin = findViewById<View>(R.id.spinner) as Spinner

        val Languages = arrayOf(
            "Select a Language", "C# Language", "HTML Language",
            "XML Language", "PHP Language"
        )
    val images = arrayOf(
            0, R.drawable.ic_launcher_background, com.google.android.material.R.drawable.ic_clock_black_24dp,
            R.drawable.ic_launcher_foreground, com.google.android.material.R.drawable.ic_m3_chip_checked_circle
        )

     val adapter: ArrayAdapter<*> = ArrayAdapter<Any?>(
            applicationContext, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item
        )

        spin!!.adapter = MyAdapter(
            this, R.layout.custom,
            Languages
        )

        //spin!!.setOnItemSelectedListener(this)

    }
}

