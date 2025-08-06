package Zoo;

public class Main {

	public static void main(String[] args) {
	
	Animal lion= new Lion();
	lion.nom="symba";
	lion.age=10;
	
	Animal oiseau=new Oiseau();
	oiseau.nom="Aigle";
	oiseau.age=8;
	
	Animal poisson= new Poisson();
		poisson.nom="requin";
		poisson.age=1;
	
	// Initialisation de la classe Zoo
	Zoo zoo=new Zoo();
	
	//Ajout des animaux dans la methode ajouterAnimal()
	zoo.ajouterAnimal(lion);
	zoo.ajouterAnimal(oiseau);
	zoo.ajouterAnimal(poisson);
	
	//Afficher tous les animaux
	
	System.out.println("----------------------------------------");
	zoo.afficherTousLesAnimaux();
	System.out.println("\n----------------------------------------");
	
	//nourrir tous les animaux
	
	System.out.println("\n----------------------------------------");
	zoo.nourrirTousLesAnimaux();
	System.out.println("----------------------------------------\n");
	
	//Deplacer tous les animaux
	zoo.deplacertouslesAnimaux();

	}

}
