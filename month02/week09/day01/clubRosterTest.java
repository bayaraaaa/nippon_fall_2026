

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class clubRosterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class clubRosterTest
{
    @Test
    public void testAddNumbersCapacity(){
        clubRoster clubRoster = new clubRoster();
        clubRoster.addMember("Nomin");
        clubRoster.addMember("Bold");
        assertEquals(2, clubRoster.getMemberCount());
    
        assertTrue(clubRoster.removeMember("Nomin"));
        assertFalse(clubRoster.removeMember("Unknown"));
        
        assertEquals(1, clubRoster.getMemberCount());
    }
}