package com.example.produit

class produit(
    var numero: Int,
    var libelle: String,
    var poids: Double,
    var prix: Double,
    var imageRes: Int = android.R.drawable.ic_menu_gallery
) {
    open fun afficher() {
        println("Numero: $numero | Libelle: $libelle | Poids: $poids | Prix: $prix")
    }
}
