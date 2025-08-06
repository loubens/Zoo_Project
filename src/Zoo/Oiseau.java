package Zoo;

public class Oiseau extends Animal {
	
	public Oiseau() {
		
	}

	public Oiseau(String nom, int age) {
		super(nom,age);
	}

	@Override
	public void sedeplacer() {
		System.out.println("L'oiseau vole");
		
	}
	
	

	@Override
	public void manger() {
		System.out.println("L'oiseau picore des graines");
	}
	
	

}
