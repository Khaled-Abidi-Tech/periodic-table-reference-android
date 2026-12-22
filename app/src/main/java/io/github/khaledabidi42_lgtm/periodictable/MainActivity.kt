package io.github.khaledabidi42_lgtm.periodictable

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.GridView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var sourceDonnees: ArrayList<ElementPeriodique>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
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

        val grille = findViewById<GridView>(R.id.gridElements)
        val donnees = ElementPeriodique.lireFichier(ASSET_ELEMENTS, this)
        sourceDonnees = donnees ?: arrayListOf()

        if (donnees == null) {
            Toast.makeText(this, R.string.erreur_chargement, Toast.LENGTH_LONG).show()
        }

        val adaptateur = AdaptateurElement(this, sourceDonnees)
        grille.adapter = adaptateur
        grille.setOnItemClickListener { _, _, position, _ ->
            val intention = Intent(this, DetailsActivity::class.java)
            intention.putExtra(DetailsActivity.EXTRA_ELEMENT, sourceDonnees[position])
            startActivity(intention)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_tableau -> {
                ouvrirDansNavigateur(getString(R.string.url_tableau))
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun ouvrirDansNavigateur(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.navigateur_indisponible, Toast.LENGTH_LONG).show()
        }
    }

    companion object {
        private const val ASSET_ELEMENTS = "elements.json"
    }
}
