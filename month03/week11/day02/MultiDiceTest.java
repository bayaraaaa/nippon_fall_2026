import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MultiDiceTest {

    @Test
    public void testInvalidSidesDefaultsToSix() {
        MultiDice d1 = new MultiDice(1);
        MultiDice dNegative = new MultiDice(-5);
        assertEquals(6, d1.getSides());
        assertEquals(6, dNegative.getSides());
    }

    @Test
    public void testRollWithinBounds() {
        // TODO 1: 20 талт шоо (new MultiDice(20)) үүсгэж, roll() методыг 200 удаа дуудна уу.
        // Буусан утга бүр 1-ээс 20 хооронд (value >= 1 && value <= 20) байгааг шалгана уу.
        MultiDice d20 = new MultiDice(20);
        for (int i = 0; i < 200; i++){
            int value = d20.roll();
            assertTrue(value >= 1 && value <= 20);
        }
        
    }

    @Test
    public void testRollSum() {
        // TODO 2: 6 талт шоон дээр rollSum(0) болон rollSum(-4) нь 0 буцаахыг шалгана уу.
        // Мөн rollSum(10) дуудахад нийлбэр нь 10-аас 60 хооронд гарахыг шалгана уу.
        MultiDice d6 = new MultiDice(6);     
        assertEquals(0, d6.rollSum(0));
        assertEquals(0, d6.rollSum(-4));
        int value = d6.rollSum(10);
        assertTrue(value >= 10 && value <= 60);
    }
}