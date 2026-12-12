import java.util.ArrayList;
import java.util.HashMap;

/**
 * Room — адал явдлын нэг өрөө: тайлбар, гарцууд ба эд зүйлс.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;
    private ArrayList<Item> items;

    /** roomDescription тайлбартай, гарцгүй, эд зүйлгүй өрөө. */
    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /** Өрөөний тайлбар ("ангид" гэх мэт). */
    public String getDescription() {
        return description;
    }

    /** direction зүгт neighbor өрөө рүү гарц тавина. */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    /** direction зүгийн хөрш өрөө; гарц байхгүй бол null. */
    public Room getExit(String direction) {
        return exits.get(direction);
    }

    /** "Гарц: north east" — байгаа гарцууд north, east, south, west дарааллаар. */
    public String getExitString() {
        String text = "Гарц:";
        String[] order = {"north", "east", "south", "west"};
        for (String direction : order) {
            if (exits.containsKey(direction)) {
                text = text + " " + direction;
            }
        }
        return text;
    }

    /**
     * item-ийг өрөөнд тавина.
     * TODO: items-д нэм.
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * "Эд зүйл: ном цүнх" — нэмсэн дарааллаар.
     * TODO: item бүрийн нэрийг " "-тэй нэм (getExitString шиг).
     */
    public String getItemString() {
        String text = "Эд зүйл:";
        for (Item item : items) {
            text = text + " " + item.getName();
        }
        return text;
    }

    /**
     * name нэртэй эд зүйлийг өрөөнөөс гаргаж буцаана; байхгүй бол null.
     * TODO: дугаартай for-оор хай, олдвол items.remove(i)-ийг буцаа.
     */
    public Item removeItem(String name) {
    for (int i = 0; i < items.size(); i++) {
        if (items.get(i).getName().equals(name)) {
            return items.remove(i);
        }
    }
    return null;
}

    /** "Чи ангид байна.", гарцууд, эд зүйл байвал тэдгээр — тус бүр шинэ мөрөнд. */
    public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();
        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }
        return text;
    }
}
