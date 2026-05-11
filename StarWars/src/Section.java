import java.util.ArrayList;

public class Section {
	// une section est un ensemble de clones affecté à une planète
	private String nom;
	private String planeteAffectation;
	private String anneeAffectation; // à améliorer eventuellement avec une date
	//les Soldats : collection de <Soldats>
	private ArrayList<Soldat> lesSoldats;
	
	public Section(String nom, String planeteAffectation, String AnneeAffectation) {
		this.nom = nom;
		this.planeteAffectation = planeteAffectation;
		this.anneeAffectation = AnneeAffectation;
		
		// création de la collection
		// Tous les éléments de cette ArrayList seront de type Soldat. 
		// A ce niveau, la liste est crée, mais vide.
		
		// A compléter et à comprendre ABSOLUMENT ! Que la force soit avec toi
		 this.lesSoldats = ;
	}
}