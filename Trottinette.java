package situation;

public class Trottinette extends Equipement {

    private int autonomie;
    public Trottinette(int id, String marque, double prix,
                       int autonomie) {

        super(id, marque, prix);
        this.autonomie = autonomie;
    }

    public int getAutonomie() {
        return autonomie;
    }
    public void setAutonomie(int autonomie) {
        this.autonomie = autonomie;
    }

    public String toString() {
        return super.toString() + ", Autonomie : " + autonomie + " km";
    }
}
