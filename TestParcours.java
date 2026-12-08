package partie2;

public class TestParcours {

	public static void main(String[] args) {
		 Parcours p1 =new Parcours("visite culturelle de la ville","Mahdia",2);
		 Parcours p2 =new Parcours("Découverte de la ville ","Monastir",4);
		 ParcoursGuide p3 = new ParcoursGuide("Visite culturelle","El Jem", 4, "Sami");
		 System.out.println(p1);
		 System.out.println(p2);
		 System.out.println(p3);
		 p2.setDuree(5);
		 System.out.println("Après modification :");
	     System.out.println(p2);
	     
	     System.out.println(" \n Manipulation des chaînes de caractères String");
	     
	     String ville = "Mahdia";
	     String activite = "Visite guidée";
	     String texte = "Java et la POO";
	     System.out.println(ville.length());
	     System.out.println(texte.charAt(0));
	     System.out.println(ville.substring(0, 3));
	     System.out.println(ville + " " + activite);
	     System.out.println(ville.concat(activite));
	     String ville1 = "Mahdia";
	     String ville2 = "Mahdia";
	     System.out.println(ville1.equals(ville2));
	     int nombre = 25;
	     String ch = String.valueOf(nombre);
	     System.out.println(ch);
	     String ch1 = "123";
	     int nb = Integer.parseInt(ch1);
	     System.out.println(nb);
	     System.out.println(ville.toUpperCase());
	     String nouvelleVille = ville;
	     System.out.println(nouvelleVille);

	}

}
