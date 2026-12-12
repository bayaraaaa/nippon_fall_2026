

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PrinterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PrinterTest
{
    @Test
    public void oneString(){
        Printer printer = new Printer();
        assertEquals("sain", printer.print("sain"));
    }
    
    @Test
    public void stringAndCount(){
        Printer printer = new Printer();
        assertEquals("ababab", printer.print("ab", 3));
    }
    
    @Test
    public void intGoesToTheNUmberVersion(){
        Printer printer = new Printer();
        assertEquals("<7>", printer.print(7));
    }
    
    @Test
    public void zaroTimeIsEmpty(){
        Printer printer = new Printer();
        assertEquals("", printer.print("ab", 0));
    }
}