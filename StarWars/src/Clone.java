


/**
 * La classe Clone modélise un soldat clone, étendant les fonctionnalités de base de la classe {@link Soldat}.
 * Elle introduit des attributs spécifiques tels que le type de clone et le numéro de couveuse.
 *
 * <p>Les types de clones valides sont :
 * <ul>
 *   <li><b>RC</b> : Republic Commando</li>
 *   <li><b>CT</b> : Clone Trooper</li>
 *   <li><b>CC</b> : Clone Commander</li>
 * </ul>
 * Par défaut, un clone est de type "CT" et provient de la couveuse 0.
 *
 * @author EvanBrissard
 * @version 7.1
 * @see Soldat
 */
public class Clone extends Soldat {
    private String type;
    private int numeroCouveuse;
    private int prixDeVente = 1500;

    // ====================== Constructeurs ======================

    /**
     * Construit un clone avec un numéro d'identification par défaut.
     * Le type est initialisé à "CT" et le numéro de couveuse à 0.
     */
    public Clone(int prixDeVente) {
        super();
        this.prixDeVente = prixDeVente;
        this.type = "CT";
        this.numeroCouveuse = 0;
    }

    /**
     * Construit un clone avec un numéro d'identification et une arme.
     * Le type est initialisé à "CT" et le numéro de couveuse à 0.
     *
     * @param arme L'arme équipée par le clone.
     */
    public Clone(int prixDeVente, Arme arme) {
        super(arme);
        this.prixDeVente = prixDeVente;
        this.type = "CT";
        this.numeroCouveuse = 0;
    }

    /**
     * Construit un clone avec une arme, un type et un numéro de couveuse.
     * Si le type fourni n'est pas valide, le type est initialisé à "CT".
     *
     * @param arme L'arme équipée par le clone.
     * @param type Le type du clone (RC, CT, CC).
     * @param numeroCouveuse Le numéro de la couveuse d'origine du clone.
     */
    public Clone(int prixDeVente, Arme arme, String type, int numeroCouveuse) {
        super(arme);
        this.prixDeVente = prixDeVente;
        
        this.type = "CT"; // Valeur par défaut
        if (verificationType(type)) {
            this.type = type;
        }
        this.numeroCouveuse = numeroCouveuse;
    }

    // ====================== Méthodes ======================

    /**
     * Vérifie si le type de clone fourni est valide.
     *
     * @param type Le type à vérifier (RC, CT, CC).
     * @return true si le type est valide, false sinon.
     */
    private boolean verificationType(String type) {
        return switch (type) {
            case "RC", "CT", "CC" -> true;
            default -> false;
        };
    }
    private int benefice( int matiPre, float coutDistri) {
    	return (int) (this.prixDeVente - matiPre - (coutDistri*this.prixDeVente));
    }

    /**
     * Retourne une représentation textuelle du clone, incluant ses caractéristiques spécifiques.
     *
     * @return Une chaîne de caractères décrivant le clone.
     */
    @Override
    public String toString() {
    	int bef = benefice(1400,0.07f);
        String affichage = super.toString();
        affichage += "Soldat             | Clone\n";
        affichage += "Type               | " + this.type + "\n";
        affichage += "Numéro de couveuse | " + this.numeroCouveuse + "\n";
        affichage += "Prix de vente      | " + this.prixDeVente + " Dataries\n";
        if (bef < 0) {
        	affichage += "Bénéfice           | " + bef + " Dataries (Perte)\n";
        }else {
        	affichage += "Bénéfice           | " + bef + " Dataries \n";
        }
        return affichage;
    }
}
