

/**
 * La classe Seatrooper modélise un soldat spécialisé dans les opérations sous-marines,
 * étendant les fonctionnalités de base de la classe {@link Soldat}.
 * Elle introduit des attributs spécifiques liés à la capacité de nage et à l'équipement sous-marin.
 *
 * <p>Par défaut, un Seatrooper peut nager pendant 5 minutes et dispose d'une bouteille d'air de 0,5 L.
 *
 * @author EvanBrissard
 * @version 3
 * @see Soldat
 */
public class Seatrooper extends Soldat {
    private int nagerMinutes = 5;
    private float capaciteBouteille = 0.5f;

    // ====================== Constructeurs ======================

    /**
     * Construit un Seatrooper avec les valeurs par défaut.
     */
    public Seatrooper() {
        super();
    }

    /**
     * Construit un Seatrooper équipé d'une arme spécifique.
     *
     * @param arme L'arme équipée par le soldat.
     */
    public Seatrooper(Arme arme) {
        super(arme);
    }

    /**
     * Construit un Seatrooper équipé d'une arme et avec une durée de nage personnalisée.
     *
     * @param arme L'arme équipée par le soldat.
     * @param nagerMinutes La durée maximale de nage en minutes.
     */
    public Seatrooper(Arme arme, int nagerMinutes) {
        super(arme);
        this.nagerMinutes = nagerMinutes;
    }

    /**
     * Construit un Seatrooper avec une durée de nage et une capacité de bouteille personnalisées.
     *
     * @param nagerMinutes La durée maximale de nage en minutes.
     * @param capaciteBouteille La capacité de la bouteille d'air en litres.
     */
    public Seatrooper(int nagerMinutes, float capaciteBouteille) {
        super();
        this.nagerMinutes = nagerMinutes;
        this.capaciteBouteille = capaciteBouteille;
    }

    /**
     * Construit un Seatrooper équipé d'une arme, avec une durée de nage et une capacité de bouteille personnalisées.
     *
     * @param arme L'arme équipée par le soldat.
     * @param nagerMinutes La durée maximale de nage en minutes.
     * @param capaciteBouteille La capacité de la bouteille d'air en litres.
     */
    public Seatrooper(Arme arme, int nagerMinutes, float capaciteBouteille) {
        super(arme);
        this.nagerMinutes = nagerMinutes;
        this.capaciteBouteille = capaciteBouteille;
    }

    // ====================== Getters ======================

    /**
     * Retourne la durée maximale de nage en minutes.
     *
     * @return La durée maximale de nage en minutes.
     */
    public int getNagerMinutes() {
        return this.nagerMinutes;
    }

    /**
     * Retourne la capacité de la bouteille d'air en litres.
     *
     * @return La capacité de la bouteille d'air en litres.
     */
    public float getCapaciteBouteille() {
        return this.capaciteBouteille;
    }

    // ====================== Setters ======================

    /**
     * Définit la durée maximale de nage en minutes.
     *
     * @param nagerMinutes La nouvelle durée maximale de nage en minutes.
     */
    public void setNagerMinutes(int nagerMinutes) {
        this.nagerMinutes = nagerMinutes;
    }

    /**
     * Définit la capacité de la bouteille d'air en litres.
     *
     * @param capaciteBouteille La nouvelle capacité de la bouteille d'air en litres.
     */
    public void setCapaciteBouteille(float capaciteBouteille) {
        this.capaciteBouteille = capaciteBouteille;
    }

    // ====================== Méthodes ======================

    /**
     * Retourne une représentation textuelle du Seatrooper, incluant ses attributs spécifiques.
     *
     * @return Une chaîne de caractères décrivant le Seatrooper.
     */
    @Override
    public String toString() {
        String message = super.toString();
        message += "Soldat             | Seatrooper\n";
        message += "Nager en minutes   | " + this.getNagerMinutes() + " minutes\n";
        message += "Bouteille d’air    | " + this.getCapaciteBouteille() + " L d'air\n";
        return message;
    }
}
