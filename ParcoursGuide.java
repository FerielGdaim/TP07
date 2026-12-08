package partie2;

public class ParcoursGuide extends Parcours {
	private String nomGuide;
	
	
	public String getNomGuide() {
		return nomGuide;
	}

	public ParcoursGuide(String intitule, String villeD , int duree,String nomGuide)
	{
		super(intitule,villeD,duree);
		this.nomGuide=nomGuide;
	}
	 public String toString() {
	        return super.toString() + ", Guide : " + nomGuide;
	    }
	 
	
}
