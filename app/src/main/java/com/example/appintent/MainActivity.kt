
package com.example.appintent

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var btEnvoyer: Button
    lateinit var tvRes: TextView
    lateinit var edNom: EditText
    lateinit var edAge: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation
        btEnvoyer = findViewById(R.id.buttonEnvoye)
        tvRes = findViewById(R.id.textViewRes)
        edNom = findViewById(R.id.editTextNom)
        edAge = findViewById(R.id.editTextAge)

        // Bouton Envoyer
        btEnvoyer.setOnClickListener {

            val nom = edNom.text.toString()
            val age = edAge.text.toString()

            if (nom.isEmpty() || age.isEmpty()) {
                tvRes.text = "Veuillez remplir tous les champs"
            } else {

                val act2 = Intent(this, MainActivityDetail::class.java)

                // Envoi des paramètres
                act2.putExtra("nom", nom)
                act2.putExtra("age", age.toInt())

                startActivityForResult(act2, 77)
            }
        }
    }

    // Récupération du résultat
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 77 && resultCode == RESULT_CANCELED) {
            tvRes.text = "Cancel"
        }

        if (requestCode == 77 && resultCode == RESULT_OK && data != null) {

            val ch = data.getStringExtra("res")
            tvRes.text = ch
        }
    }
}
