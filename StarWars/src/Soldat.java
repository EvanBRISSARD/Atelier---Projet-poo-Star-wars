/**
 * La classe Soldat modélise un soldat générique, caractérisé par un numéro d'identification unique
 * et une arme éventuelle. Si aucun arme n'est spécifiée, le soldat est considéré comme non armé.
 *
 * @author EvanBrissard
 * @version 4
 */
public class Soldat {
    private int numero;
    private static int compteurSoldat = 0;
    private Arme arme = null;

    // ====================== Constructeurs ======================

    /**
     * Construit un soldat non armé avec un numéro d'identification auto-incrémenté.
     */
    public Soldat() {
        this.numero = compteurSoldat;
        compteurSoldat++;
    }

    /**
     * Construit un soldat équipé d'une arme, avec un numéro d'identification auto-incrémenté.
     *
     * @param arme L'arme équipée par le soldat.
     */
    public Soldat(Arme arme) {
        this.numero = compteurSoldat;
        compteurSoldat++;
        this.arme = arme;
    }

    // ====================== Getters ======================

    /**
     * Retourne le numéro d'identification unique du soldat.
     *
     * @return Le numéro du soldat.
     */
    public int getNumero() {
        return this.numero;
    }

    // ====================== Setters ======================

    /**
     * Affecte une arme au soldat.
     *
     * @param arme L'arme à affecter au soldat.
     */
    public void affecteArme(Arme arme) {
        this.arme = arme;
    }

    // ====================== Méthodes ======================

    /**
     * Retourne une représentation textuelle du soldat, incluant son numéro et son arme.
     *
     * @return Une chaîne de caractères décrivant le soldat.
     */
    @Override
    public String toString() {
        String affichage = "--------------------------------------------------------\n";
        affichage += "Numéro             | " + this.numero + "\n";

        if (this.arme == null) {
            affichage += "Arme               | Pas d'arme\n";
        } else {
            affichage += "Arme               | " + this.arme.toString() + "\n";
        }
        return affichage;
    }
}
