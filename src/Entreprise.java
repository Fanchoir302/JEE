
public class Entreprise extends Client{
	
	private String raisonSociale;

	public Entreprise(String adressePostale, String email, String raisonSociale) {
		super(adressePostale, email);
		this.raisonSociale = raisonSociale;
	}

	public String getRaisonSociale() {
		return raisonSociale;
	}

	public void setRaisonSociale(String raisonSociale) {
		this.raisonSociale = raisonSociale;
	}

	@Override
	public String toString() {
		return "Entreprise [raisonSociale=" + raisonSociale + "]";
	}
	
}
