package projet_3;

public class Enseignant extends personnel  {

private String matiereEnseignant;
	
	public Enseignant() {
		
	}
	
	public Enseignant(String nom, byte age, String adresse, float salaire, String matiereEnseignant) {
		super(nom, age, adresse, salaire);
		this.matiereEnseignant = matiereEnseignant;
	}
	
	
	public Enseignant(Enseignant E) {
		super(E.nom, E.age, E.adresse, E.salaire);
		this.matiereEnseignant = E.matiereEnseignant;
	}
	
	public void setEnseignant(String nom, byte age, String adresse, float salaire, String matiereEnseignant) {
        super.setpersonnel(nom, age, adresse, salaire);
		this.matiereEnseignant = matiereEnseignant;
    }
	
	public String getMatiereEnseignant() {
		return matiereEnseignant;
	}
	
	public String toString() {
		return super.toString() + ", Matiere : " + matiereEnseignant;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
