import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Writes a single line of text to a specified file.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SingleLineWriter {

    public boolean writeRow(String filePath, String text) {
        if (filePath == null || text == null) {
            return false;
        }

        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            out.println(text);
            return true;
        } catch (IOException io) {
            return false;
        }
    }
}