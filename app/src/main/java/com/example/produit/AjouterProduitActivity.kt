package com.example.produit



import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AjouterProduitActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajouter_produit)

        val etNumero = findViewById<EditText>(R.id.etNumero)
        val etTitre = findViewById<EditText>(R.id.etTitre)
        val etPoids = findViewById<EditText>(R.id.etPoids)
        val etPrix = findViewById<EditText>(R.id.etPrix)
        val ivProduit = findViewById<ImageView>(R.id.ivProduit)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val btnCreate = findViewById<Button>(R.id.btnCreate)

        btnCancel.setOnClickListener {
            finish()
        }

        btnCreate.setOnClickListener {
            val numero = etNumero.text.toString().trim().toIntOrNull()
            val titre = etTitre.text.toString().trim()
            val poids = etPoids.text.toString().trim().toDoubleOrNull()
            val prix = etPrix.text.toString().trim().toDoubleOrNull()

            if (numero == null || titre.isEmpty() || poids == null || prix == null) {
                Toast.makeText(this, "Vérifiez tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val produit = Produit(
                numero = numero,
                libelle = titre,
                poids = poids,
                prix = prix,
                imageRes = ivProduit.tag as? Int ?: android.R.drawable.ic_menu_gallery
            )

            produit.afficher()
            Toast.makeText(
                this,
                "Créé : ${produit.libelle} - ${produit.prix} DH (${produit.poids} kg)",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}