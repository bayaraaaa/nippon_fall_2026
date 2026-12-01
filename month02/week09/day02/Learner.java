
/**
 * Write a description of class Learner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Learner
{
    private String name; 
    private int score; 
    
    public Learner(String name, int score) {
        this.name = name;
        this.score = score;
    }
    
    public String getName(){
        return name;
    }
    
    public int getScore(){
        return score;
    }
}