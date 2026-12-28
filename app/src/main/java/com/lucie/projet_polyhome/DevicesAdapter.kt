package com.lucie.projet_polyhome

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class DevicesAdapter(
    private val context: Context,
    private val dataSource: List<Device>
) : BaseAdapter()
{
    private val inflater: LayoutInflater =
        context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun getItemId(position: Int): Long {
        return dataSource[position].id.toLong()
    }

    override fun getItem(position: Int): Device {
        return dataSource[position]
    }

    override fun getCount(): Int {
        return dataSource.size
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View? {
        val rowView = inflater.inflate(R.layout.device_list_item, parent, false)
        val idField = rowView.findViewById<TextView>(R.id.lblId)
        idField.text = getItemId(position).toString()
        val typeField = rowView.findViewById<TextView>(R.id.lblType)
        typeField.text = getItem(position).type
        return rowView
    }
}