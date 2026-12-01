
/**
 * Write a description of class OrderItem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderItem
{
    private String name; 
    private String category; 
    private double price;
    
    public OrderItem(String name, String category, double price){
        this.name = name;
        this.category = category;
        this.price = price;
    }
    
    public String getCategory(){
        return category;
    }
    
    public double getPrice(){
        return price;
    }
        
}