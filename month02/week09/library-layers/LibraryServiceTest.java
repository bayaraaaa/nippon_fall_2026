import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * LibraryService-ийн тест. Бүгд ногоон болтол LibraryService-ийг засна.
 */
public class LibraryServiceTest {
    private BookRepository repository;
    private LibraryService service;

    @BeforeEach
    public void setUp() {
        repository = new BookRepository();
        repository.add(new Book("Цагаан сар", "Ганбат", 1998));
        repository.add(new Book("Хөх морь", "Сараа", 2005));
        service = new LibraryService(repository);
    }

    @Test
    public void newBooksAreAvailable() {
        assertEquals(2, service.countAvailable());
    }

    @Test
    public void borrowMarksTheBook() {
        assertTrue(service.borrow("Цагаан сар"));
        assertTrue(repository.findByTitle("Цагаан сар").isBorrowed());
        assertEquals(1, service.countAvailable());
    }

    @Test
    public void cannotBorrowTwice() {
        assertTrue(service.borrow("Цагаан сар"));
        assertFalse(service.borrow("Цагаан сар"));
    }

    @Test
    public void cannotBorrowUnknownBook() {
        assertFalse(service.borrow("Говийн зам"));
    }

    @Test
    public void returnMakesItAvailable() {
        service.borrow("Хөх морь");
        assertTrue(service.returnBook("Хөх морь"));
        assertEquals(2, service.countAvailable());
    }

    @Test
    public void cannotReturnUnborrowedBook() {
        assertFalse(service.returnBook("Хөх морь"));
    }

    @Test
    public void emptyLibraryHasNothingAvailable() {
        LibraryService empty = new LibraryService(new BookRepository());
        assertEquals(0, empty.countAvailable());
    }
    
    @Test
    public void countBorrowedAndEmpty() {
        assertEquals(0, service.countBorrowed());
        assertTrue(service.borrow("Цагаан сар"));
        assertEquals(1, service.countBorrowed());
    }
    
    @Test
    public void IsAvalableAndBorrow() {
        assertTrue(service.isAvailable("Хөх морь"));
        assertTrue(service.borrow("Хөх морь"));
        assertFalse(service.isAvailable("Хөх морь"));
        assertFalse(service.isAvailable("Говийн зам"));
    }
    
    @Test
    public void ReturnAllAndCountBorrowed() {
        assertTrue(service.borrow("Цагаан сар"));
        assertTrue(service.borrow("Хөх морь"));
        assertEquals(2, service.returnAll());
        assertEquals(2, service.countAvailable());
        assertEquals(0, service.returnAll());
    }
    
}
