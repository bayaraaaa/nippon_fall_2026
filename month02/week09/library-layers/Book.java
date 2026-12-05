/**
 * Book — Model: нэг номын өгөгдөл (нэр, зохиолч, он, зээлсэн эсэх).
 */
public class Book {
    private String title;
    private String author;
    private int year;
    private boolean borrowed;

    /** bookTitle нэртэй, bookAuthor-ийн, published онд хэвлэгдсэн ном; эхэндээ зээлээгүй. */
    public Book(String bookTitle, String bookAuthor, int published) {
        title = bookTitle;
        author = bookAuthor;
        year = published;
        borrowed = false;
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

    /** Зээлсэн бол true. */
    public boolean isBorrowed() {
        return borrowed;
    }

    /** Зээлсэн эсэхийг тохируулна. */
    public void setBorrowed(boolean value) {
        borrowed = value;
    }
}
