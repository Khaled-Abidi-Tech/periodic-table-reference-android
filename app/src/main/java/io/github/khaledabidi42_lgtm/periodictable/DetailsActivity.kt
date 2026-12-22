package io.github.khaledabidi42_lgtm.periodictable

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailsActivity : AppCompatActivity() {
    private var element: ElementPeriodique? = null
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.details)) { view, insets ->
            val barresSysteme = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                barresSysteme.left,
                barresSysteme.top,
                barresSysteme.right,
                barresSysteme.bottom
            )
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.matricule)

        @Suppress("DEPRECATION")
        val elementRecu = intent.getSerializableExtra(EXTRA_ELEMENT) as? ElementPeriodique
        element = elementRecu

        webView = findViewById(R.id.webView)
        webView.webViewClient = WebViewClient()

        val choisi = element
        if (choisi == null) {
            Toast.makeText(this, R.string.element_indisponible, Toast.LENGTH_LONG).show()
            finish()
            return
        }

        findViewById<TextView>(R.id.tvDetailNom).text = valeurOuInconnue(choisi.getNom())
        findViewById<TextView>(R.id.tvDetailNumero).text = getString(
            R.string.element_numero,
            valeurOuInconnue(choisi.getNuméro())
        )
        findViewById<TextView>(R.id.tvDetailPeriode).text = getString(
            R.string.element_periode,
            valeurOuInconnue(choisi.getPériode())
        )
        findViewById<TextView>(R.id.tvDetailMasse).text = getString(
            R.string.element_masse,
            valeurOuInconnue(choisi.getMasseAtomique())
        )
        findViewById<TextView>(R.id.tvDetailDensite).text = getString(
            R.string.element_densite,
            valeurOuInconnue(choisi.getDensité())
        )
        findViewById<TextView>(R.id.tvDetailPhase).text = getString(
            R.string.element_phase,
            valeurOuInconnue(choisi.getPhase())
        )

        webView.loadUrl(choisi.getWikiUrl().toString())
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_navigateur -> {
                ouvrirDansNavigateur(element?.getWikiUrl())
                true
            }

            R.id.action_retour -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun ouvrirDansNavigateur(url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(
                this,
                R.string.url_wikipedia_indisponible,
                Toast.LENGTH_LONG
            ).show()
            return
        }

        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.navigateur_indisponible, Toast.LENGTH_LONG).show()
        }
    }

    private fun valeurOuInconnue(value: Any?): String {
        return value?.toString() ?: getString(R.string.valeur_inconnue)
    }

    companion object {
        const val EXTRA_ELEMENT = "EXTRA_ELEMENT"
    }
}
