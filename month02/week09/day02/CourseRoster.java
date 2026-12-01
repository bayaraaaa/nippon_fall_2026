import java.util.ArrayList;

/**
 * Write a description of class CourseRoster here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CourseRoster
{
    private ArrayList<Learner> learners;
    public CourseRoster() {
        learners = new ArrayList();
    }
    
    public void addLearner(Learner l){
        if (l != null){
            learners.add(l);
        }
    }
    
    public ArrayList<Learner> getPassedLearners(){
         ArrayList<Learner> passed = new ArrayList<>(); 
         for (Learner l : learners){
             if (l.getScore() >= 60){
                 passed.add(l);
             }
         }
         return passed;
    }
    
    public void removeFailedLearners(){
        for (int i = learners.size() - 1; i >= 0; i--){
            if (learners.get(i).getScore() < 60){
                learners.remove(i); 
            }
        }
    }
    
}