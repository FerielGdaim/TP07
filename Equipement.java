package situation;

public class Equipement {
	
	private int id;
    private String marque;
    private double prix;
    private boolean disponible;

   
    public Equipement(int id, String marque, double prix) {
        this.id = id;
        this.marque = marque;
        this.prix = prix;
        this.disponible = true;
    }

  
    public int getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public double getPrix() {
        return prix;
    }

    public boolean isDisponible() {
        return disponible;
    }

  
    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    
    public void louer() {
        if (disponible) {
            disponible = false;
            System.out.println("Location effectuee !");
        } else {
            System.out.println("Equipement indisponible !");
        }
    }

 
    public void retourner() {
        disponible = true;
        System.out.println("Equipement retourne !");
    }

    public String toString() {
        return "ID : " + id + ", Marque : " + marque + ", Prix : " + prix + ", Disponible : " + disponible;
    }
}
