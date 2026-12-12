import java.util.HashMap;
import java.util.ArrayList;

/**
 * Write a description of class Dictionary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dictionary
{
    private HashMap<String, Integer> counts;
    private ArrayList<String> words;
    
    public Dictionary(){
        words = new ArrayList();
        counts = new HashMap<>();
    }
    
    public void add(String sentence){
        String sentenceWithoutSpace = sentence.trim();
        String[] parts = sentenceWithoutSpace.split("\\s+"); 
        for (int i = 0; i < parts.length; i++){
            String word = parts[i].toLowerCase();
            if(word.isEmpty()){
                continue;
            }
            Integer seen = counts.get(word);
            if (seen == null){
                counts.put(word, 1);
                words.add(word);
            } else {
                counts.put(word, seen +1);
            }
        }
    }
    
    public int countOf(String word){
        Integer seen = counts.get(word.toLowerCase());
        if (seen == null) {
            return 0; 
        }
        return seen;
    }
    
    public int distinctWords(){
        return counts.size();
    }
    
    public int totalWord(){
        int total = 0;
        for (String key : counts.keySet()){
            total = total + counts.get(key);
        }
        return total;
    }
    
}