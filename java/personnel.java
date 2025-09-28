package projet_3;

public class personnel extends personne{
	protected String adresse ;
	protected float salaire;
	
	public personnel() {

        super();
		this.adresse = "";
		this.salaire = 0;
	}
	
	public personnel(String nom , byte age , String adresse , float salaire) {
		super(nom, age); 
		this.adresse = adresse ;
		this.salaire = salaire ;
	}
	 public personnel(personnel p) {
        super(p.nom, p.age);
		this.adresse = p.adresse ;
		this.salaire = p.salaire ;
	 }
	
	 public void setpersonnel(String nom , byte age , String adresse , float salaire) {
			setPersonne(nom, age); 
		    this.adresse = adresse ;
			this.salaire = salaire ;
		}
	
	public String getAdresse() {
		return adresse ;
	}
	
	public float getSalaire() {
		return salaire ;
	}
	
	public String toString() {
		return   super.toString() +" , Adresse : " + adresse + ", salaire :" + salaire ;
	}

	

}
