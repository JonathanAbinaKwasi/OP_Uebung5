package business.sportartikel;

import java.util.ArrayList;

public class SportartikelListe<T extends Sportartikel>{
	
	private ArrayList<T> artikel;
	
	public SportartikelListe(){
		artikel = new ArrayList<T>();
	}
	
	public int getLaenge() {
		return this.artikel.size();
	}
	
	public void addObject(T obj) {
		this.artikel.add(obj);
	}
	
	public T get(int index) {
		return this.artikel.get(index);
	}
	
	public ArrayList<T> getArtikel(){
		return this.artikel;
	}
}
