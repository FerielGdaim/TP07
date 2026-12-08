package situation;

import java.util.ArrayList;

public class Agence {

    private ArrayList<Equipement> parc;
    public Agence() {
        parc = new ArrayList<Equipement>();
    }
    public void ajouter(Equipement e) {
        parc.add(e);
        System.out.println("Equipement ajoute !");
    }

    public void afficher() {

        for (Equipement e : parc) {
            System.out.println(e);
        }
    }
    public void afficherDisponibles() {

        for (Equipement e : parc) {

            if (e.isDisponible()) {
                System.out.println(e);
            }
        }
    }

    public Equipement rechercher(int id) {

        for (Equipement e : parc) {

            if (e.getId() == id) {
                return e;
            }
        }

        return null;
    }

    public void supprimer(int id) {

        Equipement e = rechercher(id);

        if (e != null) {

            parc.remove(e);
            System.out.println("Equipement supprime !");

        } else {

            System.out.println("Equipement introuvable !");
        }
    }

    public void modifierPrix(int id, double nouveauPrix) {

        Equipement e = rechercher(id);

        if (e != null) {

            e.setPrix(nouveauPrix);
            System.out.println("Prix modifie !");

        } else {

            System.out.println("Equipement introuvable !");
        }
    }
}