
public abstract class Client {
	
	private String adressePostale;
	private String email;
	
	public Client(String adressePostale, String email) {
		super();
		this.adressePostale = adressePostale;
		this.email = email;
	}

	public String getAdressePostale() {
		return adressePostale;
	}

	public void setAdressePostale(String adressePostale) {
		this.adressePostale = adressePostale;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Client [adressePostale=" + adressePostale + ", email=" + email + "]";
	}
	
}
