package projet.fst.ma.app;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

/**
 * Activité principale de l'application gérant l'interface utilisateur
 * pour la gestion des étudiants (Ajout, Recherche, Suppression).
 * 
 * Réalisé par Ayoub Yousri.
 */
public class MainActivity extends Activity {

    // Champs de saisie pour l'ajout d'un étudiant
    private EditText nom;
    private EditText prenom;
    private Button add;

    // Champs pour la recherche et la suppression par ID
    private EditText id;
    private Button rechercher;
    private Button supprimer;
    private TextView res;

    /**
     * Réinitialise les champs de saisie du nom et du prénom.
     */
    void reinitialiserChampsSaisie() {
        nom.setText("");
        prenom.setText("");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Liaison avec le fichier de mise en page XML
        setContentView(R.layout.activity_main);

        // Initialisation du service de gestion des étudiants
        final EtudiantService etudiantService = new EtudiantService(this);

        // Récupération des composants de l'interface
        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        add = findViewById(R.id.bn);

        id = findViewById(R.id.id);
        rechercher = findViewById(R.id.load);
        supprimer = findViewById(R.id.delete);
        res = findViewById(R.id.res);

        // Action lors du clic sur le bouton "Valider" (Ajouter)
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomText = nom.getText().toString().trim();
                String prenomText = prenom.getText().toString().trim();

                // Validation simple des données
                if (nomText.isEmpty() || prenomText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez saisir le nom et le prénom", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Création et enregistrement de l'étudiant
                etudiantService.ajouterEtudiant(new Etudiant(nomText, prenomText));
                reinitialiserChampsSaisie();
                res.setText("Résultat de recherche");
                afficherListeEtudiantsDansLogs(etudiantService);

                Toast.makeText(MainActivity.this, "Étudiant ajouté avec succès", Toast.LENGTH_SHORT).show();
            }
        });

        // Action lors du clic sur le bouton "Chercher"
        rechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Integer etudiantId = recupererIdSaisi();
                if (etudiantId == null) {
                    res.setText("");
                    return;
                }

                // Recherche de l'étudiant via le service
                Etudiant e = etudiantService.rechercherEtudiantParId(etudiantId);
                if (e == null) {
                    res.setText("Aucun étudiant trouvé");
                    Toast.makeText(MainActivity.this, "Étudiant introuvable", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Affichage du résultat
                res.setText(e.getNom() + " " + e.getPrenom());
            }
        });

        // Action lors du clic sur le bouton "Supprimer"
        supprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Integer etudiantId = recupererIdSaisi();
                if (etudiantId == null) {
                    return;
                }

                // Vérification de l'existence avant suppression
                Etudiant e = etudiantService.rechercherEtudiantParId(etudiantId);
                if (e == null) {
                    Toast.makeText(MainActivity.this, "Aucun étudiant à supprimer", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Suppression de l'étudiant
                etudiantService.supprimerEtudiant(e);
                res.setText("Résultat de recherche");
                afficherListeEtudiantsDansLogs(etudiantService);
                Toast.makeText(MainActivity.this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Lit et valide l'ID saisi par l'utilisateur.
     * @return L'ID sous forme d'Integer ou null si invalide.
     */
    private Integer recupererIdSaisi() {
        String txt = id.getText().toString().trim();
        if (txt.isEmpty()) {
            Toast.makeText(MainActivity.this, "Veuillez saisir un ID", Toast.LENGTH_SHORT).show();
            return null;
        }

        try {
            return Integer.parseInt(txt);
        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "ID invalide (doit être un nombre)", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    /**
     * Affiche la liste complète des étudiants dans le Logcat à des fins de débogage.
     * @param es Le service étudiant.
     */
    private void afficherListeEtudiantsDansLogs(EtudiantService es) {
        for (Etudiant e : es.recupererTousLesEtudiants()) {
            Log.d("DEBUG_APP", "ID: " + e.getId() + " | Nom: " + e.getNom() + " " + e.getPrenom());
        }
    }
}
