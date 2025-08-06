package Zoo;

public class Poisson extends Animal {
	
	public Poisson() {
		
	}

	public Poisson(String nom, int age ) {
		super(nom,age);
	}

	@Override
	public void sedeplacer() {
	System.out.println("le poisson nage");
		
	}
	
	@Override
	public void manger() {
		System.out.println("le poisson mange des algues");
	}
}
