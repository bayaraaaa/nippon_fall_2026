import java.util.HashMap;

/**
 * Write a description of class inventoryManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InventoryManager
{
    private HashMap<String, Integer> stock;
    
    public InventoryManager(){
        stock = new HashMap<>();
    }
    
    public void restockItem (String itemName, int quantity){
        if (itemName != null && quantity > 0){
            int currentQty = stock.getOrDefault(itemName, 0);
            stock.put(itemName, currentQty  + quantity);
        }
    }
    
    public boolean sellItem(String itemName, int quantity){
        int s = stock.getOrDefault(itemName, 0);
        if (quantity > 0 && s >= quantity){
            s = s - quantity;
            stock.put(itemName, s);
            return true;
        }
        return false;
    }
    
    public int checkStock(String itemName){
        return stock.getOrDefault(itemName, 0);
    }
    
}