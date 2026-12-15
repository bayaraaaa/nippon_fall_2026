import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
/**
 * The test class TextSaverTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TextSaverTest
{
    @TempDir
    Path tempDir;
    
    @Test
    public void testTextSaver() throws IOException {
        TextSaver saver = new TextSaver();
        Path file = tempDir.resolve("note.txt");
        
        assertTrue(saver.saveText(file.toString(),"Hello"));
        assertEquals("Hello", Files.readString(file));
        assertFalse(saver.saveText(null, "Text"));
        
    }
}