import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

import business.Werkzeug;

public class Main {
	
	public static void main(String[] args) {
		Werkzeug werkzeug = new Werkzeug("Schleifgeraet", "Rauhe Oberfläche", true);
		Supplier<String> sup = () -> werkzeug.getWerkzeugname();
		BooleanSupplier bSupplier = werkzeug :: isElektrowerkzeug;
		
		System.out.println("Ist das Werkzeug " + sup.get() + " ein Elektrowerkzeug? " + bSupplier.getAsBoolean());
	}	
}
