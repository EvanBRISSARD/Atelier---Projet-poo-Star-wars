/**
 * Représente une arme à longue portée, étendant la classe Arme avec une portée supplémentaire.
 * 
 * @author EvanBrissard
 * @version 2
 * @see Arme
 */
public class ArmeLongues extends Arme{
	private int porteeArme;
	// ====================== Constructeurs ======================
	/**
     * Construit une nouvelle arme longue avec un nom, une puissance et une portée spécifiés.
     *
     * @param nom le nom de l'arme
     * @param puissance la puissance de l'arme (entier positif)
     * @param porteeArme la portée de l'arme (entier positif)
     */
	public ArmeLongues(String nom, int puissance, int porteeArme) {
		super(nom, puissance);
		this.porteeArme = porteeArme;
	}
	// ====================== Getters ======================
	/**
     * Retourne la portée de l'arme.
     *
     * @return la portée de l'arme
     */
	public int getPorteeArme() {
		return this.porteeArme;
	}
	// ====================== Méthodes ======================
	 /**
     * Retourne une représentation textuelle de l'arme longue, incluant son nom, sa puissance et sa portée.
     *
     * @return une chaîne de caractères décrivant l'arme longue
     */
	public String toString() {
		String message = super.toString();
		message += ", "+this.getPorteeArme()+" de portée";
		return message;
	}
}
