package Zoo;

import java.util.ArrayList;
import java.util.List;

public class Zoo {
	
	private List<Animal> animaux;
	
	public Zoo() {
		animaux= new ArrayList();
	}
	
	
	//cette methode permet d'inserer un animal dans le zoo
	public void ajouterAnimal(Animal animal) {
		
		animaux.add(animal);
		
	}
	
//	Cette methode permet d'afficher tous les animaux dans le zoo
	public void afficherTousLesAnimaux() {
		if(animaux.isEmpty()) {
			
			System.out.println("Vide");
			return;
			
		}
			
			System.out.println("Voici la liste des animaux:");
			
			for(Animal animal :animaux) {
				
				
			System.out.println(animal.getdescription());
	
		}
	}
	
	//Cette methode permet de nourrir tous les animaux
	public void nourrirTousLesAnimaux() {
	 
		for(Animal animal : animaux) {
			animal.manger();
		}
	}
	
	//Cette methode permet de deplacer tous les animaux
	
	public void deplacertouslesAnimaux() {
		
		for(Animal animal : animaux) {
			animal.sedeplacer();
		}
	}

}
