package business.baelle;

import java.io.*;
import java.util.Vector;

import business.sportartikel.SportartikelListe;
import ownUtil.*;

 public class BaelleModel 
// 	extends Observable {
    implements Observable{
	 
	private Vector<Observer> observers = new Vector<Observer>();
  		
	private SportartikelListe<Ball> baelle = new SportartikelListe<Ball>();
	//private int anzahlBaelle;
	
	private static BaelleModel baelleModel;
	
	private BaelleModel() {		
	}
	
	public static BaelleModel getInstance() {
		if(baelleModel == null) {
			baelleModel = new BaelleModel();
		}
		return baelleModel;
	}
	/*
	private int getAnzahlBaelle() {
		return anzahlBaelle;
	}
	
	private void setAnzahlBaelle(int anzahlBaelle) {
		this.anzahlBaelle = anzahlBaelle;
	}
	*/
	/**
	 * gibt ein Array zurueck, der alle vorhandenen Baelle enthaelt.
	 * Die Laenge des Arrays entspricht der Anzahl der vorhandenen Baelle.
	 * @return Array mit Baellen
	 */
	public SportartikelListe<Ball> getBaelle() {
		return baelle;
	}
	
	public Ball gibBall(String einkaufsdatum) {
		Ball ball = null;
		int i = 0;
		for(Ball b : this.baelle.getArtikel()) {
			if(Integer.parseInt(einkaufsdatum) == this.getBaelle().get(i).getEinkaufsdatum()){
				ball = this.getBaelle().get(i);
			}
			i++;
		}
		return ball;
	}
	
	@Override
	public void addObserver(Observer obs){
		this.observers.addElement(obs);
	}
	
	@Override	
	public void removeObserver(Observer obs){
		this.observers.removeElement(obs);
	}
	
	@Override	
	public void notifyObservers(){
		for(Observer observer : this.observers){
			observer.update();
		}
	}

	// Die Fabrik-Methode wurde zum Lesen aus der CsvDatei nicht angewendet
	public void leseBaelleAusDatei()
	    throws Exception{
	    BufferedReader ein = new BufferedReader(new FileReader("Baelle.csv"));
	    /*
	   	for(int i = 0; i < this.getAnzahlBaelle(); i++) {
	   	 	this.baelle[i] = null;
	   	}
	   	this.setAnzahlBaelle(Integer.parseInt(ein.readLine()));
	   	*/
	   	String[] zeile;
	   	for(Ball b : this.baelle.getArtikel()) {
	   		zeile = ein.readLine().split(";");
	   		baelle.addObject(new Ball(
	   			Integer.parseInt(zeile[0]), 
	   			zeile[1], zeile[2], zeile[3], zeile[4], 
	   			Double.parseDouble(zeile[5])));
	   	}
	    ein.close();
//		setChanged();
    	notifyObservers();
 	}
}