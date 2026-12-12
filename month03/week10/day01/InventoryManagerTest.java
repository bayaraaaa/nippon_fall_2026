

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class InventoryManagerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class InventoryManagerTest
{
    @Test
    public void testRestockAccumulatesQuantity() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Devter", 10);
        inv.restockItem("Devter", 5);
        assertEquals(15, inv.checkStock("Devter"));
        assertEquals(0, inv.checkStock("Baihgui baraa"));
        
    }
    
    @Test
    public void testSellItemSuccess() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Uzeg", 20);
        assertTrue(inv.sellItem("Uzeg", 7));
        assertEquals(13, inv.checkStock("Uzeg"));
        
    }
    
    @Test
    public void testSellItemFailsWhenInsufficientStock() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("bal", 5);
        assertFalse(inv.sellItem("bal", 8));
        assertEquals(5, inv.checkStock("bal"));
        
    }
}