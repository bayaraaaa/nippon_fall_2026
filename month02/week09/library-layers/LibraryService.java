/**
 * LibraryService — Service: номын сангийн дүрэм (зээлэх, буцаах).
 * Номуудыг өөрөө хадгалахгүй, BookRepository-оос асууна.
 */
public class LibraryService {
    private BookRepository repository;

    /** repository-гоор ажилладаг үйлчилгээ. */
    public LibraryService(BookRepository bookRepository) {
        repository = bookRepository;
    }

    /**
     * title нэртэй номыг зээлнэ; олдсон бөгөөд зээлээгүй бол зээлээд true.
     * TODO
     */
    public boolean borrow(String title) {
        Book book = repository.findByTitle(title);
        if (book == null || book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(true);
        return true;
    }

    /**
     * title нэртэй номыг буцаана; олдсон бөгөөд зээлсэн бол буцаагаад true.
     * TODO
     */
    public boolean returnBook(String title) {
        Book book = repository.findByTitle(title);
        if (book == null || !book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(false);
        return true;
    }

    /**
     * Зээлээгүй (байгаа) номын тоо.
     * TODO
     */
    public int countAvailable() {
        int count = 0;
        for (Book book : repository.findAll()) {
            if (!book.isBorrowed()) {
                count = count + 1;
            }
        }
        return count;
    }
}
