

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PersonTest
{
    @Test
    public void personDescribesItself(){
        Person person = new Person("nomin");
        assertEquals("hun: nomin", person.describe());
    }
    
    @Test
    public void StudentExtendsTheDescription(){
        Student student = new Student("nomin", "iCode");
        assertEquals("hun: nomin, iCode", student.describe());
    }
    
    @Test
    public void studentInheritsName(){
        Student student = new Student("nomin", "iCode");
        assertEquals("nomin", student.getName());
    }
}