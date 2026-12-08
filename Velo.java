package situation;

public class Velo extends Equipement {

    private String typeVelo;
    
    public Velo(int id, String marque, double prix,
                String typeVelo) {

        super(id, marque, prix);
        this.typeVelo = typeVelo;
    }
    public String getTypeVelo() {
        return typeVelo;
    }

    public void setTypeVelo(String typeVelo) {
        this.typeVelo = typeVelo;
    }

    public String toString() {
        return super.toString()+ ", Type de velo : " + typeVelo;
    }
}