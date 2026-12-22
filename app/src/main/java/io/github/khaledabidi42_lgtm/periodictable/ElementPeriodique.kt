package io.github.khaledabidi42_lgtm.periodictable

import android.content.Context
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.io.Serializable
import java.util.Collections

class ElementPeriodique : Comparable<Any>, Serializable {
    private var nom: String? = null
    private var masseAtomique: Double? = null
    private var densité: Double? = null
    private var numéro: Int? = null
    private var période: Int? = null
    private var phase: String? = null
    private var wikiUrl: String? = null
    private var imageSpectraleUrl: String? = null

    constructor() {
        setNom(null)
        setMasseAtomique(null)
        setDensité(null)
        setNuméro(null)
        setPériode(null)
        setPhase(null)
        setWikiUrl(null)
        setImageSpectraleUrl(null)
    }

    constructor(
        nom: String?, masseAtomique: Double?, densité: Double?, numéro: Int?, période: Int?,
        phase: String?, wikiUrl: String?, imageSpectraleUrl: String?
    ) {
        setNom(nom)
        setMasseAtomique(masseAtomique)
        setDensité(densité)
        setNuméro(numéro)
        setPériode(période)
        setPhase(phase)
        setWikiUrl(wikiUrl)
        setImageSpectraleUrl(imageSpectraleUrl)
    }

    override fun compareTo(autreÉlément: Any): Int {
        return getNuméro()!!.compareTo((autreÉlément as ElementPeriodique).getNuméro()!!)
    }

    fun getNom(): String? {
        return nom
    }

    fun setNom(nom: String?) {
        this.nom = nom
    }

    fun getMasseAtomique(): Double? {
        return masseAtomique
    }

    fun setMasseAtomique(masseAtomique: Double?) {
        this.masseAtomique = masseAtomique
    }

    fun getDensité(): Double? {
        return densité
    }

    fun setDensité(densité: Double?) {
        this.densité = densité
    }

    fun getNuméro(): Int? {
        return numéro
    }

    fun setNuméro(numéro: Int?) {
        this.numéro = numéro
    }

    fun getPériode(): Int? {
        return période
    }

    fun setPériode(période: Int?) {
        this.période = période
    }

    fun getPhase(): String? {
        return phase
    }

    fun setPhase(phase: String?) {
        this.phase = phase
    }

    fun getWikiUrl(): String? {
        return wikiUrl
    }

    fun setWikiUrl(wikiUrl: String?) {
        this.wikiUrl = wikiUrl
    }

    fun getImageSpectraleUrl(): String? {
        return imageSpectraleUrl
    }

    fun setImageSpectraleUrl(imageSpectraleUrl: String?) {
        this.imageSpectraleUrl = imageSpectraleUrl
    }

    override fun toString(): String {
        return "" + this.getNuméro() + " - " + this.getNom()
    }

    companion object {
        fun lireFichier(fichier: String, ctx: Context): ArrayList<ElementPeriodique>? {
            val nomFichier = fichier

            val liste = ArrayList<ElementPeriodique>()
            try {
                val jsonString = lireJson(nomFichier, ctx) ?: return null
                val json = JSONObject(jsonString)
                val élément = json.getJSONArray("elements")

                for (i in 0 until élément.length()) {
                    val p = ElementPeriodique()

                    p.nom = élément.getJSONObject(i).getString("nom")
                    p.masseAtomique = élément.getJSONObject(i).getDouble("masse_atomique")
                    p.densité = élément.getJSONObject(i).getDouble("densite")
                    p.numéro = élément.getJSONObject(i).getInt("numero")
                    p.période = élément.getJSONObject(i).getInt("periode")
                    p.phase = élément.getJSONObject(i).getString("phase")
                    p.wikiUrl = élément.getJSONObject(i).getString("source")
                    p.imageSpectraleUrl = élément.getJSONObject(i).getString("image_spectrale")

                    liste.add(p)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
                return null
            }

            Collections.sort(liste)

            return liste
        }

        private fun lireJson(nomFichier: String, ctx: Context): String? {
            var json: String? = null

            try {
                val `is` = ctx.assets.open(nomFichier)
                val size = `is`.available()
                val buffer = ByteArray(size)
                `is`.read(buffer)
                `is`.close()
                json = String(buffer, charset("UTF-8"))
            } catch (ex: IOException) {
                ex.printStackTrace()
                return null
            }

            return json
        }
    }
}
