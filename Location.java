package situation;

public class Location {

    private int idLocation;
    private String dateDebut;
    private String dateFin;
    private Equipement equipement;

    public Location(int idLocation, String dateDebut,String dateFin, Equipement equipement) {

        this.idLocation = idLocation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.equipement = equipement;
    }

    public int getIdLocation() {
        return idLocation;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public Equipement getEquipement() {
        return equipement;
    }
    public void enregistrer() {
        equipement.louer();
    }

    public void retourner() {
        equipement.retourner();
    }
    public String toString() {
        return "Location : " + idLocation + ", Date debut : " + dateDebut + ", Date fin : " + dateFin+ ", Equipement : " + equipement;
    }
}