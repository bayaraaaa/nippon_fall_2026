import java.io.FileWriter;
import java.io.IOException;
/**
 * Write a description of class TextSaver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TextSaver
{
    public boolean saveText(String filePath, String contant){
        if (filePath == null || contant == null){
            return false;
        }
        try (FileWriter fw = new FileWriter(filePath)){
            fw.write(contant);
            return true;
        } catch (IOException e){
            return false;
        }
    }
}