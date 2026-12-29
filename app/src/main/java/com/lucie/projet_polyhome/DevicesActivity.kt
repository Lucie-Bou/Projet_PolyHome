package com.lucie.projet_polyhome

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class DevicesActivity : AppCompatActivity() {

    private var token: String? = null
    private var houseId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_devices)

        token = intent.getStringExtra("token_login")
        getHouse()
    }

    private fun getHouse()
    {
        Api().get<List<HouseResponse>>("https://polyhome.lesmoulinsdudev.com/api/houses", ::getHouseSuccess, token)
    }

    private fun getHouseSuccess(responseCode: Int, response: List<HouseResponse>?)
    {
        if(responseCode == 200 && response != null){
            houseId = response[0].houseId
            getDevices()
        }
    }

    private fun getDevices()
    {
        Api().get<DevicesResponse>("https://polyhome.lesmoulinsdudev.com/api/houses/$houseId/devices", ::getDevicesSuccess, token)
    }

    private fun getDevicesSuccess(responseCode: Int, response: DevicesResponse?)
    {
        if(responseCode == 200 && response != null){
            runOnUiThread {
                val listView = findViewById<ListView>(R.id.lstDevices)
                listView.adapter = DevicesAdapter(this, response.devices!!)
            }
        }
    }
}