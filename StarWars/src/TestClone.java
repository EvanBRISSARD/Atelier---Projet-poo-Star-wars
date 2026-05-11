public class TestClone {
	public static void main(String[] arg) {
		
		ArmeLongues blaster = new ArmeLongues("blaster", 2,5);
		ArmeLongues  blasterUutomatiqueEWeb = new ArmeLongues("blaster automatique E-Web", 5, 18);
		ArmeLongues  arcEnergétique = new ArmeLongues("Arc énergétique", 3, 50);
		Arme  sabreLaser  = new Arme("sabre laser", 86);
		Arme vibrolames = new Arme("vibrolames", 23);
		Arme matraquesZ6 = new Arme("Matraques Z6",22);
		
		Clone clone = new Clone(1500,blaster); 						 // <- Instance Clone numéro 1
		Clone clone1 = new Clone(2000); 								 // <- Instance Clone numéro 2
		Clone clone3 = new Clone(3000,blasterUutomatiqueEWeb,"RC", 2); // <- Instance Clone numéro 3
		Clone clone4 = new Clone(3500, arcEnergétique,"CC", 2);		 // <- Instance Clone numéro 4
		Clone clone5 = new Clone(2200, sabreLaser,"RC", 7);		 // <- Instance Clone numéro 5
		Clone clone6 = new Clone(4020, vibrolames,"CT", 8);		 // <- Instance Clone numéro 6
		Clone clone7 = new Clone(1765, matraquesZ6,"CT", 8);		 // <- Instance Clone numéro 7
		
		Seatrooper seatrooper = new Seatrooper(arcEnergétique, 7, 1.5f);		 // <- Instance seatrooper numéro 1
		Seatrooper seatrooper1 = new Seatrooper(11, 2f);		 // <- Instance seatrooper numéro 2
		Seatrooper seatrooper2 = new Seatrooper();		 // <- Instance seatrooper numéro 3
		
		Snowtrooper snowtrooper = new Snowtrooper(vibrolames, 7, 15);		 // <- Instance snowtrooper numéro 1
		Snowtrooper snowtrooper1 = new Snowtrooper(11, 43);		 // <- Instance snowtrooper numéro 2
		Snowtrooper snowtrooper2 = new Snowtrooper();		 // <- Instance snowtrooper numéro 3
		
		
		System.out.print(clone.toString());  // Affiche les propriétés du clone1
		System.out.print(clone1.toString()); // Affiche les propriétés du clone2
		System.out.print(clone3.toString()); // Affiche les propriétés du clone3
		System.out.print(clone4.toString()); // Affiche les propriétés du clone4
		System.out.print(clone5.toString()); // Affiche les propriétés du clone5
		System.out.print(clone6.toString()); // Affiche les propriétés du clone6
		System.out.print(clone7.toString()); // Affiche les propriétés du clone7
		
		System.out.print(seatrooper.toString()); // Affiche les propriétés du seatrooper1
		System.out.print(seatrooper1.toString()); // Affiche les propriétés du seatrooper2
		System.out.print(seatrooper2.toString()); // Affiche les propriétés du seatrooper3
		
		System.out.print(snowtrooper.toString()); // Affiche les propriétés du snowtrooper1
		System.out.print(snowtrooper1.toString()); // Affiche les propriétés du snowtrooper2
		System.out.print(snowtrooper2.toString()); // Affiche les propriétés du snowtrooper3
	}
}