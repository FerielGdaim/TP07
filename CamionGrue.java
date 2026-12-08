package situation;

public class CamionGrue extends Camion {

    private double hauteurGrue;

    public CamionGrue(int id, String marque, double prix,
                      double capacite, double hauteurGrue) {

        super(id, marque, prix, capacite);
        this.hauteurGrue = hauteurGrue;
    }


    public double getHauteurGrue() {
        return hauteurGrue;
    }

    public void setHauteurGrue(double hauteurGrue) {
        this.hauteurGrue = hauteurGrue;
    }

    public String toString() {
        return super.toString() + ", Hauteur de la grue : " + hauteurGrue + " m";
    }
}