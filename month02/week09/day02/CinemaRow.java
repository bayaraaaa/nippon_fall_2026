
/**
 * Write a description of class CinemaRow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CinemaRow
{
    private boolean[] seats;

    public CinemaRow(int totalSeats){
        if (totalSeats > 0){
            seats = new boolean[totalSeats];
        }
        seats = new boolean[10];
    }
    
    public boolean bookSeat(int seatIndex){
        if (!seats[seatIndex] && 0 <= seatIndex && seatIndex < seats.length){
            seats[seatIndex] = true;
            return true;
        }
        return false;
    }
    
    public int countFreeSeats(){
        int count = 0;
        for (int i = 0; i < seats.length; i++){
            count += i;
        }
        return count;
    }
    
}