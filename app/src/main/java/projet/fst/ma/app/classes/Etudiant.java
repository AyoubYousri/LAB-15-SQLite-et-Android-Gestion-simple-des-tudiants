package projet.fst.ma.app.classes;

/**
 * Représente un Étudiant dans le système.
 * Cette classe est un simple POJO (Plain Old Java Object) utilisé pour transporter
 * les données entre l'interface utilisateur et la base de données.
 * 
 * Réalisé par Ayoub Yousri.
 */
public class Etudiant {
    // Identifiant unique de l'étudiant (clé primaire en base de données)
    private int id;
    // Nom de famille de l'étudiant
    private String nom;
    // Prénom de l'étudiant
    private String prenom;

    /**
     * Constructeur avec paramètres pour créer un nouvel étudiant.
     * @param nom Le nom de l'étudiant.
     * @param prenom Le prénom de l'étudiant.
     */
    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    /**
     * Constructeur par défaut requis pour certaines opérations (comme le mapping DB).
     */
    public Etudiant() {
    }

    /**
     * Récupère l'identifiant technique de l'étudiant.
     * @return id identifiant entier.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant technique de l'étudiant.
     * @param id identifiant unique.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère le nom de l'étudiant.
     * @return nom sous forme de chaîne.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom de l'étudiant.
     * @param nom chaîne de caractères.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Récupère le prénom de l'étudiant.
     * @return prenom sous forme de chaîne.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Définit le prénom de l'étudiant.
     * @param prenom chaîne de caractères.
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
}
