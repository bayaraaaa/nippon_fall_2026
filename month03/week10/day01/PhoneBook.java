import java.util.HashMap;

/**
 * Write a description of class PhoneBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PhoneBook
{
    private HashMap<String, String> contacts;
    
    public PhoneBook(){
        contacts = new HashMap<>();
    }
    
    public void saveContact(String name, String phoneNumber){
        if (name != null && phoneNumber != null){
            contacts.put(name, phoneNumber);
        }
    }
    
    public String lookupNumber(String name){
        if (name == null){
            return null;
        }
        if (contacts.containsKey(name)){
            return contacts.get(name);
        }
        return "Contact not found";
    }
    
    public int getTotalContacts(){
        return contacts.size();
    }
    
}