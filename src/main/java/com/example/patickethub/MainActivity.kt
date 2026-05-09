package com.example.patickethub

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.widget.Spinner

//Ayana Aiken
//PA - Concert Ticket Mobile App
//4/29/2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val actionBar = supportActionBar
        actionBar!!.setIcon(R.mipmap.ic_launcher_foreground)
        actionBar.setDisplayUseLogoEnabled(true)
        actionBar.setDisplayShowHomeEnabled(true)

        //UI controls with the values
        val ticketQty = findViewById<EditText>(R.id.numOfTickets)
        val amtOfTicket = findViewById<TextView>(R.id.totalPrice)
        val selTicket = findViewById<Spinner>(R.id.selTickets)

        //get button and shared Preferences
        val calBtn = findViewById<Button>(R.id.btnPayment)
        calBtn.setOnClickListener {
            val ticketSelected = selTicket.selectedItem.toString()
            val ticketChoice = resources.getStringArray(R.array.strarray)


            if (ticketSelected == ticketChoice[0]) {

                val price1 = 49.99

                val totalAmt = price1 * ticketQty.text.toString().toFloat()

                amtOfTicket.text = "Ticket cost: $$totalAmt per ticket"
            }
            if (ticketSelected == ticketChoice[1]){
                val price2 = 45.99
                val totalAmt = price2 * ticketQty.text.toString().toFloat()
                amtOfTicket.text = "Ticket cost: $$totalAmt per ticket"
            }
            if (ticketSelected == ticketChoice[2]){
                val price3 = 42.99
                val totalAmt = price3 * ticketQty.text.toString().toFloat()
                amtOfTicket.text = "Ticket cost: $$totalAmt per ticket"
            }
        }
        }
    }
