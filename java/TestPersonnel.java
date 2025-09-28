package projet_3;

public class TestPersonnel {
    public static void main(String[] args) {
        
       
        personne[] tableauPersonnel = new personne[3];
       
        
        tableauPersonnel[0] = new personne("Ahmed", (byte)25);
        tableauPersonnel[1] = new personnel("Karim", (byte)35, " Casablanca", 8000.);
        tableauPersonnel[2] = new Enseignant("Dr. Smith", (byte)45, " Fès", 12000., "Informatique");
        
        System.out.println("=== AFFICHAGE DU PERSONNEL ===");
        for (personne p : tableauPersonnel) {
            System.out.println(p.toString());
        }
    }
}