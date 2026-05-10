package projet.fst.ma.app.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Classe utilitaire pour la gestion de la base de données SQLite.
 * Elle gère la création et la mise à jour du schéma de la base de données.
 * 
 * Réalisé par Ayoub Yousri.
 */
public class MySQLiteHelper extends SQLiteOpenHelper {

    // Version de la base de données (à incrémenter lors d'un changement de schéma)
    private static final int DATABASE_VERSION = 1;
    // Nom du fichier de la base de données
    private static final String DATABASE_NAME = "ecole";

    // Requête SQL pour la création de la table étudiant
    private static final String CREATE_TABLE_ETUDIANT =
            "CREATE TABLE etudiant(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nom TEXT," +
                    "prenom TEXT)";

    /**
     * Constructeur de la classe.
     * @param context Le contexte de l'application.
     */
    public MySQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * Appelé lors de la toute première création de la base de données.
     * @param db L'instance de la base de données.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Exécution de la commande de création de table
        db.execSQL(CREATE_TABLE_ETUDIANT);
    }

    /**
     * Appelé lorsque la version de la base de données est modifiée (DATABASE_VERSION).
     * @param db L'instance de la base de données.
     * @param oldVersion Ancienne version.
     * @param newVersion Nouvelle version.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Suppression de l'ancienne table si elle existe
        db.execSQL("DROP TABLE IF EXISTS etudiant");
        // Re-création de la base de données
        onCreate(db);
    }
}
