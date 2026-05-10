package projet.fst.ma.app.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.util.MySQLiteHelper;

/**
 * Service gérant les opérations CRUD pour l'entité Étudiant dans la base de données SQLite.
 * Réalisé par Ayoub Yousri.
 */
public class EtudiantService {

    // Nom de la table dans la base de données
    private static final String TABLE_NAME = "etudiant";

    // Noms des colonnes de la table
    private static final String KEY_ID = "id";
    private static final String KEY_NOM = "nom";
    private static final String KEY_PRENOM = "prenom";

    // Liste des colonnes pour les requêtes
    private static final String[] COLUMNS = {KEY_ID, KEY_NOM, KEY_PRENOM};

    private final MySQLiteHelper helper;

    /**
     * Constructeur initialisant le helper SQLite.
     * @param context Contexte de l'application.
     */
    public EtudiantService(Context context) {
        this.helper = new MySQLiteHelper(context);
    }

    /**
     * Ajoute un nouvel étudiant dans la base de données.
     * @param e L'objet Étudiant à insérer.
     */
    public void ajouterEtudiant(Etudiant e) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, e.getNom());
        values.put(KEY_PRENOM, e.getPrenom());

        // Insertion des données
        db.insert(TABLE_NAME, null, values);
        Log.d("EtudiantService", "Insertion réussie : " + e.getNom());

        db.close();
    }

    /**
     * Met à jour les informations d'un étudiant existant.
     * @param e L'objet Étudiant avec les nouvelles informations.
     */
    public void modifierEtudiant(Etudiant e) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, e.getNom());
        values.put(KEY_PRENOM, e.getPrenom());

        // Mise à jour basée sur l'ID
        db.update(TABLE_NAME, values, "id = ?", new String[]{String.valueOf(e.getId())});
        db.close();
    }

    /**
     * Recherche un étudiant par son identifiant unique.
     * @param id L'identifiant de l'étudiant à rechercher.
     * @return L'objet Étudiant trouvé ou null s'il n'existe pas.
     */
    public Etudiant rechercherEtudiantParId(int id) {
        Etudiant e = null;
        SQLiteDatabase db = helper.getReadableDatabase();

        // Exécution de la requête de sélection
        Cursor c = db.query(
                TABLE_NAME,
                COLUMNS,
                "id = ?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null,
                null
        );

        // Si un résultat est trouvé, on remplit l'objet Étudiant
        if (c.moveToFirst()) {
            e = new Etudiant();
            e.setId(c.getInt(0));
            e.setNom(c.getString(1));
            e.setPrenom(c.getString(2));
        }

        c.close();
        db.close();
        return e;
    }

    /**
     * Supprime un étudiant de la base de données.
     * @param e L'objet Étudiant à supprimer.
     */
    public void supprimerEtudiant(Etudiant e) {
        if (e == null) {
            return;
        }

        SQLiteDatabase db = helper.getWritableDatabase();
        // Suppression basée sur l'ID
        db.delete(TABLE_NAME, "id = ?", new String[]{String.valueOf(e.getId())});
        db.close();
    }

    /**
     * Récupère la liste de tous les étudiants enregistrés.
     * @return Une liste d'objets Étudiant.
     */
    public List<Etudiant> recupererTousLesEtudiants() {
        List<Etudiant> listeEtudiants = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_NAME;

        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        // Parcours du curseur pour remplir la liste
        if (cursor.moveToFirst()) {
            do {
                Etudiant e = new Etudiant();
                e.setId(cursor.getInt(0));
                e.setNom(cursor.getString(1));
                e.setPrenom(cursor.getString(2));
                listeEtudiants.add(e);
                Log.d("EtudiantService", "Chargement ID : " + e.getId());
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return listeEtudiants;
    }
}
