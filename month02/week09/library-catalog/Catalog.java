import java.util.ArrayList;

/**
 * Catalog — номын сангийн каталог.
 */
public class Catalog {
    private ArrayList<Book> books;

    /** Хоосон каталог. */
    public Catalog() {
        books = new ArrayList<>();
    }

    /** Каталогийн төгсгөлд ном нэмнэ. */
    public void addBook(Book book) {
        books.add(book);
    }

    /** Номын тоо. */
    public int getNumberOfBooks() {
        return books.size();
    }

    /** index дугаартай ном; index буруу бол null. */
    public Book getBook(int index) {
        if (index >= 0 && index < books.size()) {
            return books.get(index);
        }
        return null;
    }

    /**
     * title нэртэй эхний ном; олдохгүй бол null.
     * TODO 
     */
    public Book findBook(String title) {
        for (int i = 0; i < books.size(); i++){
            if (getBook(i).getTitle().equals(title)){
                return getBook(i);
            }
        }
        return null;
    }

    /**
     * author-ийн бүх ном, каталогийн дарааллаар (шинэ жагсаалт).
     * TODO
     */
    public ArrayList<Book> getBooksByAuthor(String author) {
        ArrayList<Book> found  = new ArrayList<>();
        for (int i = 0; i < books.size(); i++){
            if (getBook(i).getAuthor().equals(author)){
                found.add(getBook(i));
            }
        }
        return new ArrayList<>(found);
    }

    /**
     * Хамгийн эрт хэвлэгдсэн ном; ижил онтой хэд байвал эхнийх; хоосон бол null.
     * TODO
     */
    public Book getOldestBook() {
        int oldId = 1;
        for (int i = 0; i < books.size() - 1; i++){
            if (getBook(oldId).getYear() > getBook(i + 1).getYear()){
                oldId = i + 1;
            } else {
                oldId = i;
            }
        }
        return getBook(oldId);
    }

    /**
     * author-ийн бүх номыг устгаж, хэдийг устгасныг буцаана.
     * TODO
     */
    public int removeAllByAuthor(String author) {
        int count = 0;
        for (int i = 0; i < books.size(); i++){
            if (getBook(i).getAuthor().equals(author)){
                books.remove(i);
                count++;
            }
            
        }
        return count;
    }
}
