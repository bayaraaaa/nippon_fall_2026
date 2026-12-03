/**
 * Book — нэг ном: нэр, зохиолч, хэвлэгдсэн он.
 */
public class Book {
    private String title;
    private String author;
    private int year;

    /** bookTitle нэртэй, bookAuthor-ийн, published онд хэвлэгдсэн ном. */
    public Book(String bookTitle, String bookAuthor, int published) {
        title = bookTitle;
        author = bookAuthor;
        year = published;
    }

    /** Номын нэр. */
    public String getTitle() {
        return title;
    }

    /** Зохиолч. */
    public String getAuthor() {
        return author;
    }

    /** Хэвлэгдсэн он. */
    public int getYear() {
        return year;
    }
}
