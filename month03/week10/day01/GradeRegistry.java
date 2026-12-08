import java.util.HashMap;
import java.util.Map;
/**
 * Write a description of class GradeRegistry here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeRegistry
{
    private HashMap<String, Integer> scores;
    
    public GradeRegistry(){
        scores = new  HashMap<>();
    }
    
    public void recordScore(String studentId, int score){
        if (studentId != null && score >= 0 && score <= 100){
            scores.put(studentId, score);
        }
    }
    
    public double calculateAverage(){
        if (scores.isEmpty()){
            return 0.0;
        } else {
            double sum = 0.0;
            for (String key : scores.keySet()){
                sum = sum + scores.get(key);
            }
            return sum / scores.size();
        }
    }
    
    public void printAllGrades(){
        for (Map.Entry<String, Integer> entry : scores.entrySet()){
            System.out.println("ID: " + entry.getKey() + "-> Onoo: " + entry.getValue());
        }
    }
    
}