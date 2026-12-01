

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class OrderReceiptTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class OrderReceiptTest
{
    @Test
    public void testCategoryTotalUsesEquals(){
        OrderReceipt receipt= new OrderReceipt();
        receipt.addItem(new OrderItem("Alim", "Jims", 3500.0));
        receipt.addItem(new OrderItem("Talh", "Huns", 2200.0));
        receipt.addItem(new OrderItem("Banana", "Jims", 4500.0));
        
        assertEquals(8000.0, receipt.getCategoryTotal(new String("Jims")), 0.001);
        assertEquals(0.0, receipt.getCategoryTotal("Undaa"), 0.001);
    }
}