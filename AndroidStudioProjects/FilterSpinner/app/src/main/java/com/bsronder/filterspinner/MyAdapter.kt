package com.bsronder.filterspinner

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView


class MyAdapter(var country:String,var flag:String,var context: Context,var viewGroup:ViewGroup) : BaseAdapter() {

    override fun getItem(p0: Int): Any {
        return flag.length
    }

    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }

    override fun getCount(): Int {
        return 0
    }

    override fun getView(p0: Int, p1: View?, p2: ViewGroup?): View {
        val view = con
        spinner_image.setImageResource(flag)
        spinner_country.setText(country)
        return view
    }
}