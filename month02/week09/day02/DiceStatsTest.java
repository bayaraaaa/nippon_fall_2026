

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class DiceStatsTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class DiceStatsTest {
    @Test
    public void testInitialStateIsZero() {
        DiceStats stats = new DiceStats();
        assertEquals(0, stats.getTotalRolls());
        assertEquals(0, stats.getCountForFace(1));
    }
    @Test
    public void testValidRollsRecorded() {
        DiceStats stats = new DiceStats();
        stats.recordRoll(6);
        stats.recordRoll(6);
        stats.recordRoll(2);
        assertEquals(2, stats.getCountForFace(6));
        assertEquals(1, stats.getCountForFace(2));
        assertEquals(3, stats.getTotalRolls());
    }
    @Test
    public void testInvalidFaceValuesIgnored() {
    // TODO: 0 болон 7 гэсэн буруу утга өгөхөд getTotalRolls() 0 хэвээр үлдэж,
    // getCountForFace(0) болон getCountForFace(7) нь 0 буцаахыг шалгана уу
        DiceStats stats = new DiceStats();
        stats.recordRoll(0);
        stats.recordRoll(7);
        assertEquals(0, stats.getTotalRolls());
        assertEquals(0, stats.getCountForFace(0));
        assertEquals(0, stats.getCountForFace(7));
    
    }
}