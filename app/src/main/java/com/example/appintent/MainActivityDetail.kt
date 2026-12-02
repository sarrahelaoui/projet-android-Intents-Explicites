
package com.example.appintent

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivityDetail : AppCompatActivity() {

    lateinit var btConcat: Button
    lateinit var btok: Button
    lateinit var btCancel: Button

    lateinit var tvNom: TextView
    lateinit var tvAge: TextView
    lateinit var tvRes: TextView

    // Variables globales
    var vNom: String? = ""
    var vAge: Int = 0
    var vRes: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_detail)

        // Initialisation
        btConcat = findViewById(R.id.buttonConcat)
        btok = findViewById(R.id.buttonok)
        btCancel = findViewById(R.id.buttoncancel)

        tvNom = findViewById(R.id.textViewNom)
        tvAge = findViewById(R.id.textViewAge)
        tvRes = findViewById(R.id.textViewresConcat)

        // Récupération des paramètres
        val extras: Bundle? = intent.extras

        vNom = extras?.getString("nom")
        vAge = extras?.getInt("age") ?: 0

        // Affichage
        tvNom.text = vNom
        tvAge.text = vAge.toString()

        // Gestion des clics
        btCancel.setOnClickListener(lsCancel)
        btok.setOnClickListener(lsOk)
        btConcat.setOnClickListener(lsConcat)
    }

    // Bouton OK
    var lsOk = View.OnClickListener {

        val intent = Intent()

        intent.putExtra("res", vRes)

        setResult(RESULT_OK, intent)
        finish()
    }

    // Bouton Cancel
    var lsCancel = View.OnClickListener {

        setResult(RESULT_CANCELED)
        finish()
    }

    // Bouton Concat
    var lsConcat = View.OnClickListener {

        vRes = vNom + " " + vAge.toString()

        tvRes.text = vRes
    }
}
