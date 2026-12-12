import java.util.ArrayList;

/**
 * Game — iCode кампусын текст адал явдал.
 * Өрөөнүүдийг үүсгэж холбоно, тоглогч аль өрөөнд байгаа, хаанаас ирсэн, цүнхэнд юу байгааг санана.
 */
public class Game {
    private Room currentRoom;
    private Parser parser;
    private ArrayList<Item> bag;
    private ArrayList<Room> history;

    /** Газрын зургийг үүсгээд гудамжнаас эхэлнэ. */
    public Game() {
        Room outside = new Room("гудамжинд");
        Room lobby = new Room("iCode Академийн лоббид");
        Room classroom = new Room("ангид");
        Room lab = new Room("компьютерын лабораторид");
        Room library = new Room("номын санд");
        Room cafe = new Room("цайны газарт");

        outside.setExit("east", lobby);
        lobby.setExit("west", outside);
        lobby.setExit("north", classroom);
        lobby.setExit("east", lab);
        lobby.setExit("south", cafe);
        classroom.setExit("south", lobby);
        classroom.setExit("east", library);
        lab.setExit("west", lobby);
        library.setExit("west", classroom);
        cafe.setExit("north", lobby);

        classroom.addItem(new Item("ном"));
        classroom.addItem(new Item("маркер"));
        lab.addItem(new Item("ноутбук"));
        cafe.addItem(new Item("түлхүүр"));

        currentRoom = outside;
        parser = new Parser();
        bag = new ArrayList<>();
        history = new ArrayList<>();
    }

    /** Одоо байгаа өрөө. */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * direction зүгт явна; гарц байвал одоогийн өрөөг history-д хийгээд шинэ өрөөний урт тайлбар, үгүй бол "Тэр зүгт гарц алга!".
     * TODO: currentRoom-ийг солихын өмнө history-д нэм.
     */
    
    public String goRoom(String direction) {
        Room next = currentRoom.getExit(direction);
        if (next == null) {
            return "Тэр зүгт гарц алга!";
        }
        history.add(currentRoom);
        currentRoom = next;
        return currentRoom.getLongDescription();
    }
    
    /** Тоглогчийн бичсэн мөрийг гүйцэтгээд хариуг буцаана. */
    public String play(String line) {
        return processCommand(parser.parse(line));
    }

    /**
     * Сүүлд ирсэн өрөө рүүгээ буцна; буцах газаргүй бол "Буцах газар алга!".
     * TODO: history хоосон эсэхийг шалга; үгүй бол сүүлийнхийг remove хийж currentRoom болго.
     */
    /** Сүүлд ирсэн өрөө рүүгээ буцна; буцах газаргүй бол "Буцах газар алга!". */
    public String goBack() {
        if (history.isEmpty()) {
            return "Буцах газар алга!";
        }
        currentRoom = history.remove(history.size() - 1);
        return currentRoom.getLongDescription();
    }

    /** name нэртэй эд зүйл цүнхэнд байвал true. */
    public boolean carries(String name) {
        for (Item item : bag) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /** name нэртэй эд зүйлийг өрөөнөөс цүнхэнд хийнэ: "Авлаа: ном"; байхгүй бол "Энд тийм зүйл алга!". */
    public String takeItem(String name) {
        Item item = currentRoom.removeItem(name);
        if (item == null) {
            return "Энд тийм зүйл алга!";
        }
        bag.add(item);
        return "Авлаа: " + name;
    }

    /**
     * Командын эхний үгээр go, back, look, take, quit-ийн аль нэгийг хийнэ.
     * TODO: back → goBack().
     */
    public String processCommand(Command command) {
        String word = command.getCommandWord();
        if (word == null) {
            return "Юу хийх вэ?";
        }
        if (word.equals("go")) {
            if (!command.hasSecondWord()) {
                return "Хаашаа явах вэ?";
            }
            return goRoom(command.getSecondWord());
        }
        if (word.equals("back")) {
            return goBack();
        }
        if (word.equals("look")) {
            return currentRoom.getLongDescription();
        }
        if (word.equals("take")) {
            if (!command.hasSecondWord()) {
                return "Юуг авах вэ?";
            }
            return takeItem(command.getSecondWord());
        }
        if (word.equals("quit")) {
            return "Баяртай!";
        }
        return "Ийм команд мэдэхгүй: " + word;
    }
}
