
/**
 * Write a description of class CakeCustomer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CakeCustomer extends Customer
{
    public CakeCustomer(String name){
        super(name);
    }
    
    @Override
    public int getServiceMinutes() {
        return 10;
    }
    
}