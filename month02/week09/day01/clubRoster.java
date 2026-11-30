import java.util.ArrayList;

/**
 * Write a description of class clubRoster here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class clubRoster
{
    private ArrayList<String> members;
    
    public clubRoster(){
        members = new ArrayList();
    }
    
    public void addMember(String name){
        members.add(name);
    }
    
    public boolean removeMember(String name){
        return members.remove(name);
    }
    
    public int getMemberCount(){
        return members.size();
    }
    
}