package library;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookRentalSytemTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream origOut = System.out;
    
    @BeforeEach
    void setup() {
        // Clear the library before each test
        BookRentalSytem.clearLibrary();

        // Redirect System.out to capture printed output
        outContent.reset();
        System.setOut(new PrintStream(outContent));
    }
    
    @AfterEach
    void teardown() {
        System.setOut(origOut);
        System.out.println(outContent.toString());
    }
    
    @AfterAll
    static void tearDownAll() {
        System.out.println("All tests are done");
    }
    
    @DisplayName("Book Creation")
    @Order(1)
    @Test
    void testBookCreation_AddBook_ReturnNotNullAndNotRented() {
        System.out.println("Running Test Book Creation");
        Book book = new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954);
        assertNotNull(book, "Book is not be null after creation");
        assertFalse(book.isRented(), "Book is not be rented by default");
    }

    @DisplayName("Rent Method")
    @Order(2)
    @Test
    void testRentMethod_NotRentedInitiallyAndWhenRentIsCalled_ReturnBookIsRented() {
        System.out.println("Running Test Rent Method");
        Book book = new Book("To Kill a Mockingbird", "Harper Lee", 1960);
        assertFalse(book.isRented(), "Book is not rented initially");
        book.rent();
        assertTrue(book.isRented(), "Book is rented after rent() method");
    }

    @DisplayName("Add Books Method")
    @Order(3)
    @Test
    void testAddBookMethod_NotRentedInitiallyAndWhenRentIsCalled_ReturnBookIsRented() {
        System.out.println("Running Test Add Books Method");
        BookRentalSytem.addBooks();
        assertEquals(4, BookRentalSytem.getLibrarySize(), "Library has 4 books");
    }
    
    @DisplayName("Rent Books with Valid Index")
    @Order(4)
    @Test
    void testRentBooks_ValidIndexProvided_CorrectBooksAreRented() {
        System.out.println("Running Test Rent Books with Valid Index");  
        BookRentalSytem.clearLibrary();
        Book fiction = new FictionBook("The Lord of the Rings", "J.R.R. Tolkien", 1954);
        Book nonFiction = new NonFictionBook("The Tipping Point", "M. Gladwell", 2000);
        BookRentalSytem.getLibrary().add(fiction);
        BookRentalSytem.getLibrary().add(nonFiction);

        fiction.rent();

        assertTrue(fiction.isRented(), "Fiction book should be rented");
        assertFalse(nonFiction.isRented(), "Non-fiction book should not be rented");
    }
    
    
    @DisplayName("Rent Books with Invalid Index")
    @Order(5)
    @Test
    void testRentBooks_InvalidIndexProvided_NoBookIsRented(){
        System.out.println("Running Test Rent Books with Invalid Index");

        BookRentalSytem.clearLibrary();
        BookRentalSytem.getLibrary().add(
                new FictionBook("The Tipping Point", "M. Gladwell", 2000));

        assertThrows(IndexOutOfBoundsException.class, () -> {
            BookRentalSytem.getLibrary().get(5).rent(); 
        }, "Renting with an invalid index should throw IndexOutOfBoundsException");

        assertFalse(BookRentalSytem.getLibrary().get(0).isRented(),
                "Book should not be rented when invalid index is used");
    }
    
//    @DisplayName("Display All Books")
//    @Order(6)
//    @Test
//    void testDisplayAllBooks_AddFictionAndNonFiction_ReturnTrue() {
//        System.out.println("Running Test Display All Books");
//        
//        BookRentalSytem.addBooks();
//        BookRentalSytem.displayAllBooks();
//        
//        String actualOutput = outContent.toString();
//        assertTrue(actualOutput.contains("The Lord of the Rings"), 
//                "Output should contain first book title");
//            assertTrue(actualOutput.contains("J.R.R. Tolkien"), 
//                "Output should contain first book author");
//            assertTrue(actualOutput.contains("1954"), 
//                "Output should contain first book year");
//            assertTrue(actualOutput.contains("To Kill a Mockingbird"), 
//                "Output should contain second book title");
//    }
    
    @Test
    void testDisplayAllBooks_addFictionAndNonFiction_correctOutputDisplayed() {
        System.out.println("Running Test Display All Books");

        // Arrange: add 1 fiction and 1 non-fiction book
        Book fiction = new FictionBook("To Kill a Mockingbird", "Harper Lee", 1960);
        Book nonFiction = new NonFictionBook("The Tipping Point", "M. Gladwell", 2000);

        BookRentalSytem.getLibrary().add(fiction);
        BookRentalSytem.getLibrary().add(nonFiction);

        BookRentalSytem.displayAllBooks();

        String actualOutput = outContent.toString();

        assertTrue(actualOutput.contains("To Kill a Mockingbird\tHarper Lee\t1960"),
                "Output should contain To Kill a Mockingbird    Harper Lee  1960");
        assertTrue(actualOutput.contains("The Tipping Point\tM. Gladwell\t2000"),
                "Output should contain To Kill a Mockingbird    Harper Lee  1960");
    }
    
    @DisplayName("Display Rented Books")
    @Order(7)
    @Test
    void testDisplayRentedBooks_oneBookRented_correctOutputDisplayed() {
        System.out.println("Running Test Display Rented Books");

        BookRentalSytem.getLibrary().add(new FictionBook("The Lord of the Rings", "J.R.R. Tolkien", 1954));
        BookRentalSytem.getLibrary().add(new NonFictionBook("The Tipping Point", "M. Gladwell", 2000));
        BookRentalSytem.getLibrary().get(0).rent();
        BookRentalSytem.displayRentedBooks();

        String actualOutput = outContent.toString();

        assertTrue(actualOutput.contains("The Lord of the Rings"),
                "Output should contain The Lord of the Rings");
        assertTrue(actualOutput.contains("J.R.R. Tolkien"),
                "Output should contain J.R.R. Tolkien");
        assertTrue(actualOutput.contains("1954"),
                "Output should contain 1954");
    }
    
    @DisplayName("Main Function")
    @Test
    void testMain_ReturnVoid() {
        BookRentalSytem.main(null);
    }

}
