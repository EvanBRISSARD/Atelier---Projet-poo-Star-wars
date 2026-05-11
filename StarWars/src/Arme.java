/**
 * Représente une arme avec un nom et une puissance associée.
 * 
 * @author EvanBrissard
 * @version 3
 */
public class Arme {
	private String nom;
	private int puissance;
	// ====================== Constructeurs ======================
	/**
     * Construit une nouvelle arme avec un nom et une puissance spécifiés.
     *
     * @param nom le nom de l'arme
     * @param puissance la puissance de l'arme (entier positif)
     */
	public Arme(String nom2, int puissance2) {
		this.nom = nom2;
		this.puissance = puissance2;
	}
	// ====================== Getters ======================
	/**
     * Retourne le nom de l'arme.
     *
     * @return le nom de l'arme
     */
	public String getNom() {
		return this.nom;
	}
	
	/**
     * Retourne la puissance de l'arme.
     *
     * @return la puissance de l'arme
     */
	public int getPuissance() {
		return this.puissance;
	}
	// ====================== Méthodes ======================
	/**
     * Retourne une représentation textuelle de l'arme, incluant son nom et sa puissance.
     *
     * @return une chaîne de caractères décrivant l'arme
     */
	public String toString() {
		String information = this.getNom()+", Puissance "+ this.getPuissance();
		return information;
	}
}