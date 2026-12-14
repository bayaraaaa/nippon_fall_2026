import java.util.ArrayList;

/**
 * Cafe — iCode-ийн цайны газрын дараалал.
 * Шинээр ирсэн нь араас зогсоно, урд байгаа нь эхэлж үйлчлүүлнэ (queue).
 */
public class Cafe {
    private ArrayList<Customer> line;

    /** Хоосон дараалалтай цайны газар. */
    public Cafe() {
        line = new ArrayList<>();
    }

    /** customer дарааллын ард зогсоно. */
    public void join(Customer customer) {
        line.add(customer);
    }

    /** Дараалалд хэдэн хүн байна. */
    public int getLineLength() {
        return line.size();
    }

    /**
     * Дараалал дахь бүх хүнд үйлчлэх нийт минут.
     * TODO: line-ийн хүн бүрийн getServiceMinutes()-ийг нэм.
     */
    public int totalMinutes() {
        int total = 0;
        for(Customer c : line){
            total += c.getServiceMinutes();
        }
        return total;
    }

    /**
     * Урд байгаа хүнийг дарааллаас гаргаж буцаана; хоосон бол null.
     * TODO: хоосон бол null; үгүй бол урд талынхыг (0) remove хийж буцаа.
     */
    public Customer serveNext() {
        if (line.isEmpty()){
            return null;
        }
        return line.remove(0);
    }
}
