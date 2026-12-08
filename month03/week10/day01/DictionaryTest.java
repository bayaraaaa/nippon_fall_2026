

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class DictionaryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class DictionaryTest
{
    @Test
    public void countsEachWord(){
        Dictionary dictionary = new Dictionary();
        dictionary.add("""
        Lorem Ipsum is simply dummy text of the printing and typesetting industry. 
        Lorem Ipsum has been the industry's standard dummy text ever since 1966, 
        when designers at Letraset and James Mosley, the librarian at St Bride Printing Library in London, 
        took a 1914 Cicero translation and scrambled it to make dummy text for Letraset's Body Type sheets. 
        It has survived not only many decades, but also the leap into electronic typesetting, 
        remaining essentially unchanged. 
        It was popularised thanks to these sheets and more recently with desktop publishing software 
        like Aldus PageMaker and Microsoft Word including versions of Lorem Ipsum .
        """);
        assertEquals(3, dictionary.countOf("Lorem"));
        assertEquals(3, dictionary.countOf("Ipsum"));
        assertEquals(3, dictionary.countOf("text"));
        assertEquals(100, dictionary.totalWord());
    }
    @Test
    public void totalsAndDistinct(){
        Dictionary counter = new Dictionary();
        counter.add("a b a");
        assertEquals(2, counter.distinctWords());
        assertEquals(3, counter.totalWord());
    }
    
}