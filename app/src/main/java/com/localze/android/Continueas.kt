package com.localze.android

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.*
import util.ConnectionManager

class Continueas : AppCompatActivity() {

    private val rl_continueAs: android.widget.RelativeLayout
        get() = findViewById(R.id.rl_continueAs)

    private val btnseller: android.widget.Button
        get() = findViewById(R.id.btnseller)

    private val btnCustomer: android.widget.Button
        get() = findViewById(R.id.btnCustomer)

    private val progress_continue: android.widget.ProgressBar
        get() = findViewById(R.id.progress_continue)

    private val rl_retryContinueAs: android.widget.RelativeLayout
        get() = findViewById(R.id.rl_retryContinueAs)

    private val retryContinueAs: android.widget.Button
        get() = findViewById(R.id.retryContinueAs)

    var firebaseUser: FirebaseUser? = null
    private lateinit var userDatabase: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_continueas)
        progress_continue.visibility = View.GONE
        retryContinueAs.setOnClickListener {
            if (ConnectionManager().checkConnectivity(this)) {
                rl_continueAs.visibility = View.VISIBLE
                rl_retryContinueAs.visibility = View.GONE
                this.recreate()
            } else {
                rl_continueAs.visibility = View.GONE
                rl_retryContinueAs.visibility = View.VISIBLE
            }
        }



        btnCustomer.setOnClickListener {
            progress_continue.visibility = View.VISIBLE
            if (ConnectionManager().checkConnectivity(this)) {
                rl_continueAs.visibility = View.VISIBLE
                rl_retryContinueAs.visibility = View.GONE
                customer()
            } else {
                rl_continueAs.visibility = View.GONE
                rl_retryContinueAs.visibility = View.VISIBLE
            }
        }
        btnseller.setOnClickListener {
            progress_continue.visibility = View.VISIBLE
            if (ConnectionManager().checkConnectivity(this)) {
                rl_continueAs.visibility = View.VISIBLE
                rl_retryContinueAs.visibility = View.GONE
                seller()
            } else {
                rl_continueAs.visibility = View.GONE
                rl_retryContinueAs.visibility = View.VISIBLE
            }
        }


    }


    private fun seller() {
        firebaseUser = FirebaseAuth.getInstance().currentUser
        userDatabase =
            FirebaseDatabase.getInstance().reference.child("seller").child(firebaseUser!!.uid)
        userDatabase!!.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    progress_continue.visibility = View.GONE
                    startActivity(Intent(this@Continueas, Home_seller::class.java))
                    finish()
                } else {
                    progress_continue.visibility = View.GONE
                    val phone = intent.getStringExtra("phone1")
                    val intent = Intent(this@Continueas, Registerdetails_seller::class.java)
                    startActivity(intent)
                    finish()


                }

            }

            override fun onCancelled(error: DatabaseError) {

            }


        })
    }

    private fun customer() {
        firebaseUser = FirebaseAuth.getInstance().currentUser
        userDatabase =
            FirebaseDatabase.getInstance().reference.child("users").child(firebaseUser!!.uid)
        userDatabase!!.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    progress_continue.visibility = View.GONE
                    startActivity(Intent(this@Continueas, Home::class.java))
                    finish()
                } else {
                    progress_continue.visibility = View.GONE
                    val intent = Intent(this@Continueas, Registerdetails::class.java)
                    startActivity(intent)
                    finish()


                }
            }

            override fun onCancelled(error: DatabaseError) {

            }


        })

    }

    override fun onBackPressed() {
        finishAffinity()
    }
}