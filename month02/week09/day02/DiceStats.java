
/**
 * Write a description of class DiceStats here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DiceStats
{
    private int[] counts;
    
    public DiceStats(){
        counts = new int[6];
    }
    
    public void recordRoll(int faceValue){
         if (faceValue >= 1 && faceValue <= 6){
              counts[faceValue - 1] += 1;
         }
    }
    
    public int getCountForFace(int faceValue){
        if (faceValue >= 1 && faceValue <= 6){
              return counts[faceValue - 1];
         }
        return 0;
    }
    
    public int getTotalRolls(){
        int count = 0;
        for (int i = 0; i < counts.length; i++){
            count += counts[i];
        }
        return count;
    }
}