package io.github.khaledabidi42_lgtm.periodictable

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class AdaptateurElement(
    private val contexte: Context,
    private val sourceDonnees: List<ElementPeriodique>
) : BaseAdapter() {
    override fun getCount(): Int {
        return sourceDonnees.size
    }

    override fun getItem(position: Int): Any {
        return sourceDonnees[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val itemView = convertView
            ?: LayoutInflater.from(contexte).inflate(R.layout.item_element, parent, false)
        val element = sourceDonnees[position]

        itemView.findViewById<TextView>(R.id.tvNumero).text = contexte.getString(
            R.string.element_numero,
            valeurOuInconnue(element.getNuméro())
        )
        itemView.findViewById<TextView>(R.id.tvNom).text = contexte.getString(
            R.string.element_nom,
            valeurOuInconnue(element.getNom())
        )
        itemView.findViewById<TextView>(R.id.tvPeriode).text = contexte.getString(
            R.string.element_periode,
            valeurOuInconnue(element.getPériode())
        )
        itemView.findViewById<TextView>(R.id.tvMasse).text = contexte.getString(
            R.string.element_masse,
            valeurOuInconnue(element.getMasseAtomique())
        )
        itemView.findViewById<TextView>(R.id.tvDensite).text = contexte.getString(
            R.string.element_densite,
            valeurOuInconnue(element.getDensité())
        )
        itemView.findViewById<TextView>(R.id.tvPhase).text = contexte.getString(
            R.string.element_phase,
            valeurOuInconnue(element.getPhase())
        )

        return itemView
    }

    private fun valeurOuInconnue(value: Any?): String {
        return value?.toString() ?: contexte.getString(R.string.valeur_inconnue)
    }
}
