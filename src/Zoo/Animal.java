package Zoo;

public abstract class Animal {
	
	protected String nom;
	protected int age;
	
	public Animal() {
		
	}
	
  public  Animal(String nom, int age) {
		this.nom=nom;
		this.age=age;
	}
	
	abstract void sedeplacer();
	
	void manger() {
		System.out.println("l'animal mange");
	}
	
	String getdescription() {
		return "le nom de l'animal est:"+ nom +" et son age est:"+age+ "ans";
	}
	

}
