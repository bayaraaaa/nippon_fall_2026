import java.util.ArrayList;

/**
 * Write a description of class BookmarkList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BookmarkList
{
    private ArrayList<String> urls;
    
    public BookmarkList(){
        urls = new ArrayList();
    }
    
    public void addUrl(String url){
        if (url != null && !url.isEmpty()){
            urls.add(url);
        }
    }
    
    public String getUrl(int index){
        if (index >= 0 && index < urls.size()){
            return urls.get(index);
        }
        return null;
    }
    
    public int getCount(){
        return urls.size();
    }
    
    
}