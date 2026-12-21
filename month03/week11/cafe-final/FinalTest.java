import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Баасангийн өргөтгөл: хүлээлтийн статистик ба тайлан.
 */
public class FinalTest {
    private Simulation quiet;

    @BeforeEach
    public void setUp() {
        quiet = new Simulation(42, 0);
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.getCafe().join(new CoffeeCustomer("Бат"));
        quiet.getCafe().join(new TeaCustomer("Номин"));
    }

    @Test
    public void nobodyWaitsWhenServedAtOnce() {
        Simulation one = new Simulation(42, 0);
        one.getCafe().join(new TeaCustomer("Сараа"));
        one.step();
        assertEquals(0, one.averageWait());
    }

    @Test
    public void averageWaitOfThree() {
        quiet.run(5);
        assertEquals(3, quiet.getServed());
        assertEquals(1, quiet.averageWait());
    }

    @Test
    public void reportShowsEverything() {
        quiet.run(5);
        assertEquals("Минут: 5 · Ирсэн: 0 · Үйлчилсэн: 3 · Хамгийн урт: 3 · Дундаж хүлээлт: 1",
                quiet.report());
    }

    @Test
    public void busyCafeMakesPeopleWait() {
        Simulation busy = new Simulation(42, 50);
        busy.run(120);
        assertTrue(busy.averageWait() > 10);
    }
    
    @Test
    public void averageWaitWithNobodyServedIsZero() {
        Simulation sim = new Simulation(42, 0);
        sim.getCafe().join(new LunchCustomer("Тэмүүлэн"));
        sim.run(2);
        assertEquals(0, sim.averageWait());
    }
}
