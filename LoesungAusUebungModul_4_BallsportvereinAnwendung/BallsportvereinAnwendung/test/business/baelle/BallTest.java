package business.baelle;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import business.baelle.Ball;

public class BallTest {
	private Ball ball;
	
	@BeforeEach
	void setup() throws Exception {
		ball = new Ball(0, null, null, null, null, 0);
	}
	
	@Test
    void testUeberpruefeSportart() throws Exception {
        Ball obj = new Ball(0, null, null, null, null, 0);
        
        boolean ergebnis = obj.ueberpruefeSportart();

       
        assertFalse(ergebnis, "Wenn sportart null ist, sollte false zurückgegeben werden.");
    }

    @Test
    void testUeberpruefeSportart1() throws Exception {
       
        Ball obj = new Ball(0, null, null, null, null, 0);
        obj.setSportart("Fußball"); 
        
        boolean ergebnis = obj.ueberpruefeSportart();

       
        assertTrue(ergebnis, "Wenn sportart gesetzt ist, sollte true zurückgegeben werden.");
    }
}
