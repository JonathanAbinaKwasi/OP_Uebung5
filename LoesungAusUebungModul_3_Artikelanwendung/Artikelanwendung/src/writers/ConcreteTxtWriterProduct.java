package writers;

import java.io.*;
import java.util.ArrayList;

import business.Artikel;

public class ConcreteTxtWriterProduct extends WriterProduct{
	
	@Override
	public void schreibeArtikel(int anzahlArtikel, ArrayList<Artikel> artikel) 
		throws IOException{
		BufferedWriter aus = new BufferedWriter(new FileWriter("Artikel.txt"));
		aus.write(anzahlArtikel + "");
		aus.newLine();
		for(Artikel a : artikel) {
			aus.write(a.getArtikelnummer() + "");
			aus.newLine();
			aus.write(a.getArtikelname());
			aus.newLine();
			aus.write(a.getBasispreis() + "");
			aus.newLine();		
		}
		aus.close();
	}	

}
