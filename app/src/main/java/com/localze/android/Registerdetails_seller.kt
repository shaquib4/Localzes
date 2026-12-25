package com.localze.android

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.view.View
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import util.ConnectionManager

class Registerdetails_seller : AppCompatActivity() {

    private val rl_RegisterSeller: android.widget.RelativeLayout
        get() = findViewById(R.id.rl_RegisterSeller)

    private val edtregNameSeller: android.widget.EditText
        get() = findViewById(R.id.edtregNameSeller)

    private val edtregemailSeller: android.widget.EditText
        get() = findViewById(R.id.edtregemailSeller)

    private val btnRegSeller: android.widget.Button
        get() = findViewById(R.id.btnRegSeller)

    private val rl_retryRegisterSeller: android.widget.RelativeLayout
        get() = findViewById(R.id.rl_retryRegisterSeller)

    private val retryRegisterSeller: android.widget.Button
        get() = findViewById(R.id.retryRegisterSeller)

    private lateinit var auth: FirebaseAuth
    var firebaseUser: FirebaseUser? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registerdetails_seller)
        auth = FirebaseAuth.getInstance()
        retryRegisterSeller.setOnClickListener {
            if (ConnectionManager().checkConnectivity(this)){
                rl_retryRegisterSeller.visibility= View.VISIBLE
                rl_RegisterSeller.visibility=View.GONE
                this.recreate()
            }else{
                rl_retryRegisterSeller.visibility= View.GONE
                rl_RegisterSeller.visibility=View.VISIBLE
            }
        }
        btnRegSeller.setOnClickListener {

            if (ConnectionManager().checkConnectivity(this)){
                rl_retryRegisterSeller.visibility= View.VISIBLE
                rl_RegisterSeller.visibility=View.GONE
                register()
            }else{
                 rl_retryRegisterSeller.visibility= View.GONE
                rl_RegisterSeller.visibility=View.VISIBLE            }


        }
    }

    private fun register() {
        val name = edtregNameSeller.text.trim().toString()
        val email = edtregemailSeller.text.trim().toString()



        if (edtregNameSeller.text.trim().toString().isEmpty()) {
            edtregNameSeller.error = "please enter password"
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(edtregemailSeller.text.trim().toString()).matches()) {
            edtregemailSeller.error = "Please enter valid email"
            edtregemailSeller.requestFocus()
            return
        }
        val intent = Intent(this, MapsActivity2::class.java)
        intent.putExtra("name", name)
        intent.putExtra("email", email)
        startActivity(intent)
        finish()

    }

    override fun onBackPressed() {
        finishAffinity()
    }


}