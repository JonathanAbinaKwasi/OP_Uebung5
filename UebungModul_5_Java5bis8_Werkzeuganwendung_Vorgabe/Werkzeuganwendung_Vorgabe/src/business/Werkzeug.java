package business;

public class Werkzeug {
	
	private String werkzeugname; 
	private String kategorie;
	private boolean elektrowerkzeug;
	
	public Werkzeug(String werkzeugname, String kategorie, boolean elektrowerkzeug) {
		super();
		this.werkzeugname = werkzeugname;
		this.kategorie = kategorie;
		this.elektrowerkzeug = elektrowerkzeug;
	}
	
	public String getWerkzeugname() {
		return werkzeugname;
	}
	
	public void setWerkzeugname(String werkzeugname) {
		this.werkzeugname = werkzeugname;
	}
	
	public String getKategorie() {
		return kategorie;
	}
	
	public void setKategorie(String kategorie) {
		this.kategorie = kategorie;
	}
	
	public boolean isElektrowerkzeug() {
		return elektrowerkzeug;
	}

	void setElektrowerkzeug(boolean elektrowerkzeug) {
		this.elektrowerkzeug = elektrowerkzeug;
	} 
	

	@Override
	public String toString() {
		String ergebnis = this.getWerkzeugname() + ", "
				+ "Kategorie " + "\"" + this.getKategorie() + "\", ";
		if(!this.isElektrowerkzeug()) {
			ergebnis = ergebnis + "kein ";
		}
		ergebnis = ergebnis + " Elektrowerkzeug";
		return ergebnis;
	}

}
