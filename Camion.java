package situation;

public class Camion extends Equipement {
	
	    private double capacite;
	    
	    public Camion(int id, String marque, double prix,
	                  double capacite) {

	        super(id, marque, prix);
	        this.capacite = capacite;
	    }

	    public double getCapacite() {
	        return capacite;
	    }
	    
	    public void setCapacite(double capacite) {
	        this.capacite = capacite;
	    }

	    public String toString() {
	        return super.toString() + ", Capacite : " + capacite + " tonnes";
	    }
	
}
