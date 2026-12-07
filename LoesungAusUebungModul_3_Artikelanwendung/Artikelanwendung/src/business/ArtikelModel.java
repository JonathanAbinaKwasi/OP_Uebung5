package business;

import java.io.*;
import java.util.ArrayList;
import readers.*;
import writers.*;

public class ArtikelModel {
	
	private ArrayList<Artikel> artikel = new ArrayList<Artikel>();
	private int anzahlArtikel;
	
	private int getAnzahlArtikel() {
		return anzahlArtikel;
	}

	private void setAnzahlArtikel(int anzahlArtikel) {
		this.anzahlArtikel = anzahlArtikel;
	}
  
	public void leseArtikelAusCsvDatei()
        throws IOException{
		ReaderCreator readerCreator = new ConcreteCsvReaderCreator();
		ReaderProduct reader = readerCreator.factoryMethod();
		//this.setAnzahlArtikel(reader.leseAnzahlArtikel());
		this.artikel = reader.leseArtikel();
	}
	
	public void schreibeArtikelInTxtDatei()
	    throws IOException{
		WriterCreator writerCreator = new ConcreteTxtWriterCreator();
		WriterProduct writer = writerCreator.factoryMethod();
		writer.schreibeArtikel(this.getAnzahlArtikel(), this.artikel);
	}
	
	public void schreibeArtikelInKonsole()
		throws IOException{
		WriterCreator writerCreator = new ConcreteKonsoleWriterCreator();
		WriterProduct writer = writerCreator.factoryMethod();
		writer.schreibeArtikel(this.getAnzahlArtikel(), this.artikel);
	}

}
