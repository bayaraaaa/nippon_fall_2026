import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * Catalog-ийн тест. Бүгд ногоон болтол Catalog-ийг засна.
 */
public class CatalogTest {
    private Catalog catalog;

    @BeforeEach
    public void setUp() {
        catalog = new Catalog();
    }

    @Test
    public void newCatalogIsEmpty() {
        assertEquals(0, catalog.getNumberOfBooks());
    }

    @Test
    public void findBookInEmptyCatalog() {
        assertNull(catalog.findBook("Цагаан сар"));
    }

    @Test
    public void findBookReturnsTheMatch() {
        catalog.addBook(new Book("Цагаан сар", "Ганбат", 1998));
        catalog.addBook(new Book("Хөх морь", "Сараа", 2005));
        assertEquals("Сараа", catalog.findBook(new String("Хөх морь")).getAuthor());
    }

    @Test
    public void booksByAuthorKeepTheOrder() {
        catalog.addBook(new Book("Цагаан сар", "Ганбат", 1998));
        catalog.addBook(new Book("Хөх морь", "Сараа", 2005));
        catalog.addBook(new Book("Говийн зам", "Ганбат", 2012));
        ArrayList<Book> found = catalog.getBooksByAuthor("Ганбат");
        assertEquals(2, found.size());
        assertEquals("Цагаан сар", found.get(0).getTitle());
        assertEquals("Говийн зам", found.get(1).getTitle());
        assertEquals(3, catalog.getNumberOfBooks());
    }

    @Test
    public void oldestOfEmptyIsNull() {
        assertNull(catalog.getOldestBook());
    }

    @Test
    public void oldestOfMany() {
        catalog.addBook(new Book("Хөх морь", "Сараа", 2005));
        catalog.addBook(new Book("Цагаан сар", "Ганбат", 1998));
        catalog.addBook(new Book("Говийн зам", "Ганбат", 2012));
        assertEquals("Цагаан сар", catalog.getOldestBook().getTitle());
    }

    @Test
    public void oldestTieKeepsFirst() {
        catalog.addBook(new Book("Нэг", "Болд", 2000));
        catalog.addBook(new Book("Хоёр", "Болд", 2000));
        assertEquals("Нэг", catalog.getOldestBook().getTitle());
    }

    @Test
    public void removeAllByAuthorAdjacent() {
        catalog.addBook(new Book("Цагаан сар", "Ганбат", 1998));
        catalog.addBook(new Book("Говийн зам", "Ганбат", 2012));
        catalog.addBook(new Book("Хөх морь", "Сараа", 2005));
        assertEquals(2, catalog.removeAllByAuthor("Ганбат"));
        assertEquals(1, catalog.getNumberOfBooks());
        assertEquals("Хөх морь", catalog.getBook(0).getTitle());
    }
}
