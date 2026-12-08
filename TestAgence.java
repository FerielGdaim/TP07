package situation;

public class TestAgence {

    public static void main(String[] args) {
        Agence agence = new Agence();

        Camion c1 = new Camion(1, "Mercedes", 200, 10);

        CamionGrue cg1 = new CamionGrue(
                2, "Volvo", 350, 15, 20);

        Velo v1 = new Velo(
                3, "Decathlon", 15, "VTT");

        Trottinette t1 = new Trottinette(
                4, "Xiaomi", 25, 40);

        agence.ajouter(c1);
        agence.ajouter(cg1);
        agence.ajouter(v1);
        agence.ajouter(t1);

        System.out.println(" \n Tous les equipements ");
        agence.afficher();

    
        System.out.println("\n Equipements disponibles");
        agence.afficherDisponibles();


        System.out.println("\n Recherche ");

        Equipement e = agence.rechercher(2);

        if (e != null) {
            System.out.println(e);
        } else {
            System.out.println("Equipement introuvable");
        }

        System.out.println("\n Modification");
        agence.modifierPrix(1, 250);

        System.out.println("\n Location ");

        Location l1 = new Location(
                101, "08/12/2026", "10/12/2026", v1);

        l1.enregistrer();

        System.out.println("\n Disponibilites apres location ");
        agence.afficherDisponibles();

        System.out.println("\n Retour ");
        l1.retourner();

        System.out.println("\n Suppression ");
        agence.supprimer(4);

        System.out.println("\n Parc final ");
        agence.afficher();
    }
}