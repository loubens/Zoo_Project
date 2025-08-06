package Zoo;

public class Lion extends Animal {
	
	public Lion()
	{
		
	}
	public Lion(String nom, int age) {
		super(nom,age);
	}
	

	@Override
	public void sedeplacer() {
		System.out.println("le lion court");
		
	}
	
	
	
	@Override
	public void manger() {
		System.out.println("le lion mange de la viande");
	}

}
