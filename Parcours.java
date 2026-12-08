package partie2;

public class Parcours {
	private String intitule;
	private String villeD;
	private int duree; 
	 
	public Parcours(String intitule, String villeD, int duree) {
		this.intitule=intitule;
		this.villeD=villeD;
		this.duree=duree;
	}

	public String getIntitule() {
		return intitule;
	}


	public String getVilleD() {
		return villeD;
	}

	public int getDuree() {
		return duree;
	}

	public void setDuree(int duree) {
		this.duree = duree;
	}
	 public String toString() {
	     return "Intitule : " + intitule + ", Ville : " + villeD + ", Duree : " + duree + " heures";}
	
}
