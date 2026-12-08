
/**
 * Write a description of class Printer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Printer
{
    public String print(String text){
        return text;
    }
    
    public String print(int number){
        return "<" + number + ">";
    }
    
    public String print(String text, int loop){
        String result = "";
        for (int i = 0; i < loop; i++) {
            result += text;
        }
        return result;
    }
}