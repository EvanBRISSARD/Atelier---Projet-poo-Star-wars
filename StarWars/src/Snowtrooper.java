

/**
 * La classe Snowtrooper modélise un soldat spécialisé dans les opérations en milieu polaire,
 * étendant les fonctionnalités de base de la classe {@link Soldat}.
 * Elle introduit des attributs spécifiques liés à la gestion de l'énergie et à l'équipement adapté au froid.
 *
 * <p>Par défaut, un Snowtrooper dispose d'une cellule énergétique de 0 jour et d'un pourcentage d'utilisation de 0 %.
 *
 * @author EvanBrissard
 * @version 3
 * @see Soldat
 */
public class Snowtrooper extends Soldat {
    private int celluleEnergetique = 0;
    private int pourcentageUtilisation = 0;

    // ====================== Constructeurs ======================

    /**
     * Construit un Snowtrooper avec les valeurs par défaut.
     */
    public Snowtrooper() {
        super();
    }

    /**
     * Construit un Snowtrooper équipé d'une arme spécifique.
     *
     * @param arme L'arme équipée par le soldat.
     */
    public Snowtrooper(Arme arme) {
        super(arme);
    }

    /**
     * Construit un Snowtrooper équipé d'une arme et avec une capacité de cellule énergétique personnalisée.
     *
     * @param arme L'arme équipée par le soldat.
     * @param celluleEnergetique La durée d'autonomie de la cellule énergétique en jours.
     */
    public Snowtrooper(Arme arme, int celluleEnergetique) {
        super(arme);
        this.celluleEnergetique = celluleEnergetique;
    }

    /**
     * Construit un Snowtrooper avec une capacité de cellule énergétique et un pourcentage d'utilisation personnalisés.
     *
     * @param celluleEnergetique La durée d'autonomie de la cellule énergétique en jours.
     * @param pourcentageUtilisation Le pourcentage d'utilisation actuel de la cellule énergétique.
     */
    public Snowtrooper(int celluleEnergetique, int pourcentageUtilisation) {
        super();
        this.celluleEnergetique = celluleEnergetique;
        this.pourcentageUtilisation = pourcentageUtilisation;
    }

    /**
     * Construit un Snowtrooper équipé d'une arme, avec une capacité de cellule énergétique et un pourcentage d'utilisation personnalisés.
     *
     * @param arme L'arme équipée par le soldat.
     * @param celluleEnergetique La durée d'autonomie de la cellule énergétique en jours.
     * @param pourcentageUtilisation Le pourcentage d'utilisation actuel de la cellule énergétique.
     */
    public Snowtrooper(Arme arme, int celluleEnergetique, int pourcentageUtilisation) {
        super(arme);
        this.celluleEnergetique = celluleEnergetique;
        this.pourcentageUtilisation = pourcentageUtilisation;
    }

    // ====================== Getters ======================

    /**
     * Retourne la durée d'autonomie de la cellule énergétique en jours.
     *
     * @return La durée d'autonomie de la cellule énergétique en jours.
     */
    public int getCelluleEnergetique() {
        return this.celluleEnergetique;
    }

    /**
     * Retourne le pourcentage d'utilisation actuel de la cellule énergétique.
     *
     * @return Le pourcentage d'utilisation actuel de la cellule énergétique.
     */
    public int getPourcentageUtilisation() {
        return this.pourcentageUtilisation;
    }

    // ====================== Setters ======================

    /**
     * Définit la durée d'autonomie de la cellule énergétique en jours.
     *
     * @param celluleEnergetique La nouvelle durée d'autonomie de la cellule énergétique en jours.
     */
    public void setCelluleEnergetique(int celluleEnergetique) {
        this.celluleEnergetique = celluleEnergetique;
    }

    /**
     * Définit le pourcentage d'utilisation actuel de la cellule énergétique.
     *
     * @param pourcentageUtilisation Le nouveau pourcentage d'utilisation actuel de la cellule énergétique.
     */
    public void setPourcentageUtilisation(int pourcentageUtilisation) {
        this.pourcentageUtilisation = pourcentageUtilisation;
    }

    // ====================== Méthodes ======================

    /**
     * Retourne une représentation textuelle du Snowtrooper, incluant ses attributs spécifiques.
     *
     * @return Une chaîne de caractères décrivant le Snowtrooper.
     */
    @Override
    public String toString() {
        String message = super.toString();
        message += "Soldat             | Snowtrooper\n";
        message += "Capacité cellule   | " + this.getCelluleEnergetique() + " jours\n";
        message += "Pourcentage usage  | " + this.getPourcentageUtilisation() + "%\n";
        return message;
    }
}
