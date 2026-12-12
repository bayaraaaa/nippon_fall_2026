

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PhoneBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PhoneBookTest
{
    @Test
    public void testSaveAndLookupContact(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        assertEquals("9911-0000", pb.lookupNumber("Sarnai"));
        assertEquals(1, pb.getTotalContacts());
    }
    
    @Test
    public void testOverwriterExistingContact(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        pb.saveContact("Sarnai", "9911-2222");
        assertEquals("9911-2222", pb.lookupNumber("Sarnai"));
        assertEquals(1, pb.getTotalContacts());
    }
    
    @Test
    public void testMissingContactReturbsMessage(){
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Sarnai", "9911-0000");
        pb.saveContact("Sarnai", "9911-2222");
        assertEquals("9911-2222", pb.lookupNumber("Sarnai"));
        assertEquals(1, pb.getTotalContacts());
        assertEquals("Contact not found", pb.lookupNumber("bayaraa"));
    }
}