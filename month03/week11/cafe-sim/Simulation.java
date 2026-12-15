import java.util.Random;

/**
 * Simulation — цайны газрыг минут минутаар алхуулна.
 * Минут бүр: arrivalChance хувийн магадлалтай шинэ хүн ирнэ, лангуу нэг минут ажиллана.
 */
public class Simulation {
    private Cafe cafe;
    private Random random;
    private int arrivalChance;
    private int minute;
    private int arrived;
    private int served;
    private int longestLine;
    private Customer current;
    private int minutesLeft;

    /** seed-ээр санамсаргүй тоо үүсгэнэ; arrivalChance — минут бүр хүн ирэх магадлал (0–100). */
    public Simulation(long seed, int arrivalChance) {
        cafe = new Cafe();
        random = new Random(seed);
        this.arrivalChance = arrivalChance;
    }

    /** Дараалал (тестэд хүн шууд нэмэхэд). */
    public Cafe getCafe() {
        return cafe;
    }

    /** Хэдэн минут өнгөрсөн. */
    public int getMinute() {
        return minute;
    }

    /** Хэдэн хүн ирсэн. */
    public int getArrived() {
        return arrived;
    }

    /** Хэдэн хүнд үйлчилж дууссан. */
    public int getServed() {
        return served;
    }

    /** Дарааллын хамгийн их урт. */
    public int getLongestLine() {
        return longestLine;
    }

    /**
     * name нэртэй санамсаргүй төрлийн үйлчлүүлэгч: nextInt(4) нь 0 энгийн, 1 цай, 2 кофе, 3 хоол.
     * TODO: random.nextInt(4)-оор төрлийг сонго.
     */
    public Customer randomCustomer(String name) {
        return new Customer(name);
    }

    /**
     * Лангуу нэг минут ажиллана: хүнгүй бол дараагийнхыг авна, дуусвал served нэмэгдэнэ.
     * TODO: current, minutesLeft-ээр нэг минут ажилла.
     */
    public void serveOneMinute() {
    }

    /**
     * Нэг минут: магадлалаар хүн ирнэ, дарааллын уртыг тэмдэглэнэ, лангуу ажиллана.
     * TODO: random.nextInt(100) < arrivalChance бол хүн ирнэ; longestLine; serveOneMinute; minute.
     */
    public void step() {
    }

    /**
     * minutes удаа step хийнэ.
     * TODO: minutes удаа step.
     */
    public void run(int minutes) {
    }
}
