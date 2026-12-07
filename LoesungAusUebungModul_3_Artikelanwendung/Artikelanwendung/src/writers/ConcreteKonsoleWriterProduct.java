package writers;

import java.io.*;
import java.util.ArrayList;

import business.Artikel;

public class ConcreteKonsoleWriterProduct extends WriterProduct{
	
	@Override
	public void schreibeArtikel(int anzahlArtikel, ArrayList<Artikel> artikel) 
		throws IOException{
		System.out.println("Anzahl vorhandener Artikel: " + anzahlArtikel + "");
		System.out.println("");
		for(Artikel a : artikel) {
			System.out.println("Artikelnummer: " + a.getArtikelnummer());
			System.out.println("Artikelname:   " + a.getArtikelname());
			System.out.println("Basispreis:    " + a.getBasispreis());
			System.out.println("");
		}    
	}	

}
