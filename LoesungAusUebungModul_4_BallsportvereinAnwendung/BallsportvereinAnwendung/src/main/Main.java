package main;

import business.baelle.Ball;
import business.sportartikel.Sportartikel;
import business.sportartikel.SportartikelListe;
import gui.baelle.BaelleControl;
import gui.sportartikel.SportartikelControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

	public static void testSportartikelListe() {
		try {
			//SportartikelListe<String> listeStrings = new SportartikelListe<>();
			//SportartikelListe<Integer> listeIntegers = new SportartikelListe<>();
			Ball ball1 = new Ball(20230701, "Leder", "Basketball", "inGebrauch", "Spiel", 59.90);
			Ball ball2 = new Ball(20230801, "Leder", "Fussball", "inGebrauch", "Spiel", 49.90);
			SportartikelListe<Sportartikel> listeSportartikel = new SportartikelListe<>();
			listeSportartikel.addObject(ball1);
			listeSportartikel.addObject(ball2);
			SportartikelListe<Ball> listeBaelle = new SportartikelListe<>();
			listeBaelle.addObject(ball1);
			listeBaelle.addObject(ball2);
			
			for(int i = 0; i < listeSportartikel.getLaenge(); i++) {
				System.out.println(listeSportartikel.get(i).gibZurueck(';'));
			}
			for(int i = 0; i < listeBaelle.getLaenge(); i++) {
				System.out.println(listeBaelle.get(i).gibZurueck(';'));
			}
		}
		catch(Exception exc) {
			exc.printStackTrace();
		}
	}

	@Override
	public void start(Stage primaryStage) {
		new BaelleControl(primaryStage);
		Stage fensterSportartikel = new Stage();
		new SportartikelControl(fensterSportartikel);
	}

	public static void main(String[] args) {
		//launch(args);
		testSportartikelListe();
	}

}
