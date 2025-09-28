package projet_3;

public class personne {

	
     protected String nom ;
	 protected byte age ;
	 
	 public personne () {
		 this.nom = "" ; 
		 this.age = 0 ;
	 }
	public personne( String nom , byte age) {
		this.nom = nom; 
		this.age = age ;
	}

	public personne(personne p) {
		this.nom = p.nom ;
		this.age = p.age ;
	}
	public void setPersonne(String nom , byte age) {
		this.nom = nom;
		this.age = age;
		
	}
	public String getNom() {
		return nom ;
	}
	public byte getAge() {
		return age ;
	}
	public String toString() {
		return "Nom : " + nom + ", age :" + age ;
	}
}
