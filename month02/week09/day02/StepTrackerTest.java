

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class StepTrackerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class StepTrackerTest
{
    @Test
    public void testInitialStepsAreZero(){
        StepTracker st = new StepTracker();
        assertEquals(0, st.getTotalSteps());
    }
    
    @Test
    public void testRecordValSteps(){
        StepTracker st = new StepTracker();
        st.recordSteps(0, 5000);
        st.recordSteps(6, 7500);
        assertEquals(12500, st.getTotalSteps());
    }
    
    @Test
    public void testInitialDayOrNegativeStepRejected(){
        StepTracker st = new StepTracker();
        assertFalse(st.recordSteps(-1, 3000));
        assertFalse(st.recordSteps(7, 3000));
        assertFalse(st.recordSteps(2, -100));
        assertEquals(0, st.getTotalSteps());
    }
    
    
    
}