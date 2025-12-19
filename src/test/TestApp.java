package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import library.BookRentalSytem;
import library.FictionBook;
import library.NonFictionBook;

public final class TestApp {

    private TestApp() {
        super();

    }

    /**
     *
     * @param args
     */
    public static void main(final String[] args) {

        StringBuilder a = new StringBuilder("abc");
        StringBuilder b = a.append("de");

        b = b.append("f").append("g");
        System.out.println("a=" + a);
        System.out.println("b=" + b);
        
        

    }
}











//
//
//import java.util.ArrayList;
//
////Base Book class
//class Book {
// private String title;
// private String author;
// private int yearPublished;
// private boolean isRented;
// 
// // Constructor
// public Book(String title, String author, int yearPublished) {
//     this.title = title;
//     this.author = author;
//     this.yearPublished = yearPublished;
//     this.isRented = false;
// }
// 
// // Getter methods
// public String getTitle() {
//     return title;
// }
// 
// public String getAuthor() {
//     return author;
// }
// 
// public int getYearPublished() {
//     return yearPublished;
// }
// 
// public boolean isRented() {
//     return isRented;
// }
// 
// // Rent method
// public void rent() {
//     this.isRented = true;
// }
// 
// // Display book information
// public String getBookInfo() {
//     return title + " by " + author + " (" + yearPublished + ")";
// }
//}
//
////FictionBook class
//class FictionBook extends Book {
// public FictionBook(String title, String author, int yearPublished) {
//     super(title, author, yearPublished);
// }
//}
//
////NonFictionBook class
//class NonFictionBook extends Book {
// public NonFictionBook(String title, String author, int yearPublished) {
//     super(title, author, yearPublished);
// }
//}
//
////Main BookRentalSystem class
//public class BookRentalSystem {
// static ArrayList<Book> library = new ArrayList<>();
// 
// // Method to add books to the library
// public static void addBooks() {
//     library.add(new FictionBook("The Lord of the Rings", "J.R.R. Tolkien", 1954));
//     library.add(new FictionBook("To Kill a Mockingbird", "Harper Lee", 1960));
//     library.add(new NonFictionBook("The Tipping Point", "M. Gladwell", 2000));
//     library.add(new NonFictionBook("Guns, Germs, and Steel", "Jared Diamond", 1997));
// }
// 
// // Method to rent books
// public static void rentBooks() {
//     // Rent the first and third books (index 0 and 2)
//     if (library.size() > 0) {
//         library.get(0).rent();
//     }
//     if (library.size() > 2) {
//         library.get(2).rent();
//     }
// }
// 
// // Method to display all books in the library
// public static void displayAllBooks() {
//     System.out.println("===== ALL BOOKS IN LIBRARY =====");
//     for (int i = 0; i < library.size(); i++) {
//         Book book = library.get(i);
//         String category = (book instanceof FictionBook) ? "Fiction" : "Non-Fiction";
//         String status = book.isRented() ? "[RENTED]" : "[AVAILABLE]";
//         System.out.println((i + 1) + ". " + book.getBookInfo() + " - " + category + " " + status);
//     }
//     System.out.println();
// }
// 
// // Method to display only rented books
// public static void displayRentedBooks() {
//     System.out.println("===== RENTED BOOKS =====");
//     boolean hasRentedBooks = false;
//     for (Book book : library) {
//         if (book.isRented()) {
//             String category = (book instanceof FictionBook) ? "Fiction" : "Non-Fiction";
//             System.out.println("- " + book.getBookInfo() + " - " + category);
//             hasRentedBooks = true;
//         }
//     }
//     if (!hasRentedBooks) {
//         System.out.println("No books have been rented yet.");
//     }
//     System.out.println();
// }
// 
// // Main method
// public static void main(String[] args) {
//     System.out.println("Welcome to the Book Rental System!\n");
//     
//     // Add books to the library
//     addBooks();
//     System.out.println("Books added to the library successfully!\n");
//     
//     // Display all books before renting
//     displayAllBooks();
//     
//     // Rent some books
//     rentBooks();
//     System.out.println("Some books have been rented.\n");
//     
//     // Display all books after renting
//     displayAllBooks();
//     
//     // Display only rented books
//     displayRentedBooks();
// }
//}


//////////////////////
///
///import java.util.ArrayList;

// Base Book class
//class Book {
//    private String title;
//    private String author;
//    private int yearPublished;
//    private boolean isRented;
//    
//    // Constructor
//    public Book(String title, String author, int yearPublished) {
//        this.title = title;
//        this.author = author;
//        this.yearPublished = yearPublished;
//        this.isRented = false;
//    }
//    
//    // Getter methods
//    public String getTitle() {
//        return title;
//    }
//    
//    public String getAuthor() {
//        return author;
//    }
//    
//    public int getYearPublished() {
//        return yearPublished;
//    }
//    
//    public boolean isRented() {
//        return isRented;
//    }
//    
//    // Rent method
//    public void rent() {
//        this.isRented = true;
//    }
//    
//    // Display book information
//    public String getBookInfo() {
//        return title + " by " + author + " (" + yearPublished + ")";
//    }
//}
//
//// FictionBook class
//class FictionBook extends Book {
//    public FictionBook(String title, String author, int yearPublished) {
//        super(title, author, yearPublished);
//    }
//}
//
//// NonFictionBook class
//class NonFictionBook extends Book {
//    public NonFictionBook(String title, String author, int yearPublished) {
//        super(title, author, yearPublished);
//    }
//}
//
//// Main BookRentalSystem class
//public class BookRentalSystem {
//    static ArrayList<Book> library = new ArrayList<>();
//    
//    // Method to add books to the library
//    public static void addBooks() {
//        library.add(new FictionBook("The Lord of the Rings", "J.R.R. Tolkien", 1954));
//        library.add(new FictionBook("To Kill a Mockingbird", "Harper Lee", 1960));
//        library.add(new NonFictionBook("The Tipping Point", "M. Gladwell", 2000));
//        library.add(new NonFictionBook("Guns, Germs, and Steel", "Jared Diamond", 1997));
//    }
//    
//    // Method to rent books
//    public static void rentBooks() {
//        // Rent the first and third books (index 0 and 2)
//        if (library.size() > 0) {
//            library.get(0).rent();
//        }
//        if (library.size() > 2) {
//            library.get(2).rent();
//        }
//    }
//    
//    // Method to display all books in the library
//    public static void displayAllBooks() {
//        for (Book book : library) {
//            System.out.println(book.getTitle() + "\t" + book.getAuthor() + "\t" + book.getYearPublished());
//        }
//    }
//    
//    // Method to display only rented books
//    public static void displayRentedBooks() {
//        System.out.println("Books rented:");
//        for (Book book : library) {
//            if (book.isRented()) {
//                System.out.println(book.getTitle() + "\t" + book.getAuthor() + "\t" + book.getYearPublished());
//            }
//        }
//    }
//    
//    // Helper method to clear the library
//    public static void clearLibrary() {
//        library.clear();
//    }
//    
//    // Helper method to get library size
//    public static int getLibrarySize() {
//        return library.size();
//    }
//    
//    // Main method
//    public static void main(String[] args) {
//        System.out.println("Welcome to the Book Rental System!\n");
//        
//        // Add books to the library
//        addBooks();
//        System.out.println("Books added to the library successfully!\n");
//        
//        // Display all books before renting
//        displayAllBooks();
//        
//        // Rent some books
//        rentBooks();
//        System.out.println("Some books have been rented.\n");
//        
//        // Display all books after renting
//        displayAllBooks();
//        
//        // Display only rented books
//        displayRentedBooks();
//    }
//}

/* ========================================
 * JUnit Test Class
 * ========================================
 * Save this as BookRentalSystemTest.java
 * Make sure to add JUnit 5 to your project dependencies
 */

/*
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class BookRentalSystemTest {
    
    // ByteArrayOutputStream to capture printed output
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @BeforeEach
    void setup() {
        // Clear the library before each test
        BookRentalSystem.clearLibrary();
        // Redirect System.out to capture printed output
        outContent.reset();
        System.setOut(new PrintStream(outContent));
    }
    
    @Test
    void testAddBooks() {
        // Test that books are added correctly
        BookRentalSystem.addBooks();
        assertEquals(4, BookRentalSystem.getLibrarySize(), 
            "Library should contain 4 books after adding");
    }
    
    @Test
    void testClearLibrary() {
        // Add books and then clear
        BookRentalSystem.addBooks();
        BookRentalSystem.clearLibrary();
        assertEquals(0, BookRentalSystem.getLibrarySize(), 
            "Library should be empty after clearing");
    }
     @Test
    void testBookCreation() {
        // Create a new FictionBook
        Book fictionBook = new FictionBook("1984", "George Orwell", 1949);
        
        // Check that the book is not null
        assertNotNull(fictionBook, "Book should not be null after creation");
        
        // Check that the book is not rented by default
        assertFalse(fictionBook.isRented(), 
            "Book should not be rented by default");
        
        // Create a new NonFictionBook
        Book nonFictionBook = new NonFictionBook("Sapiens", "Yuval Noah Harari", 2011);
        
        // Check that the book is not null
        assertNotNull(nonFictionBook, "Book should not be null after creation");
        
        // Check that the book is not rented by default
        assertFalse(nonFictionBook.isRented(), 
            "Book should not be rented by default");
    }
    @Test
    void testRentMethod() {
        // Create a new book
        Book book = new FictionBook("The Hobbit", "J.R.R. Tolkien", 1937);
        
        // Verify the book is initially not rented
        assertFalse(book.isRented(), 
            "Book should not be rented initially");
        
        // Call the rent() method
        book.rent();
        
        // Verify the book status is now changed to rented
        assertTrue(book.isRented(), 
            "Book should be rented after calling rent() method");
    }
     @Test
    void testAddBooksMethod() {
        // Verify the library is initially empty (cleared by setup)
        assertEquals(0, BookRentalSystem.getLibrarySize(), 
            "Library should be empty initially");
        
        // Add 1 fiction book
        BookRentalSystem.addBook(new FictionBook("Harry Potter", "J.K. Rowling", 1997));
        
        // Check if the size is 1
        assertEquals(1, BookRentalSystem.getLibrarySize(), 
            "Library should contain 1 book after adding 1 fiction book");
        
        // Add 1 non-fiction book
        BookRentalSystem.addBook(new NonFictionBook("Educated", "Tara Westover", 2018));
        
        // Check if the size is 2
        assertEquals(2, BookRentalSystem.getLibrarySize(), 
            "Library should contain 2 books after adding 1 fiction and 1 non-fiction book");
    }
    @Test
    void testRentBooks() {
        // Add books and rent some
        BookRentalSystem.addBooks();
        BookRentalSystem.rentBooks();
        
        // Check that the first and third books are rented
        assertTrue(BookRentalSystem.library.get(0).isRented(), 
            "First book should be rented");
        assertFalse(BookRentalSystem.library.get(1).isRented(), 
            "Second book should not be rented");
        assertTrue(BookRentalSystem.library.get(2).isRented(), 
            "Third book should be rented");
        assertFalse(BookRentalSystem.library.get(3).isRented(), 
            "Fourth book should not be rented");
    }
    
    @Test
    void testBookInstanceTypes() {
        // Test that books are of correct types
        BookRentalSystem.addBooks();
        
        assertTrue(BookRentalSystem.library.get(0) instanceof FictionBook, 
            "First book should be FictionBook");
        assertTrue(BookRentalSystem.library.get(1) instanceof FictionBook, 
            "Second book should be FictionBook");
        assertTrue(BookRentalSystem.library.get(2) instanceof NonFictionBook, 
            "Third book should be NonFictionBook");
        assertTrue(BookRentalSystem.library.get(3) instanceof NonFictionBook, 
            "Fourth book should be NonFictionBook");
    }
    
    @Test
    void testDisplayAllBooks() {
        // Test the output of displayAllBooks
        BookRentalSystem.addBooks();
        BookRentalSystem.displayAllBooks();
        
        String actualOutput = outContent.toString();
        
        // Check that the output contains expected strings
        assertTrue(actualOutput.contains("ALL BOOKS IN LIBRARY"), 
            "Output should contain header");
        assertTrue(actualOutput.contains("The Lord of the Rings"), 
            "Output should contain first book title");
        assertTrue(actualOutput.contains("J.R.R. Tolkien"), 
            "Output should contain first book author");
        assertTrue(actualOutput.contains("1954"), 
            "Output should contain first book year");
        assertTrue(actualOutput.contains("To Kill a Mockingbird"), 
            "Output should contain second book title");
        assertTrue(actualOutput.contains("The Tipping Point"), 
            "Output should contain third book title");
        assertTrue(actualOutput.contains("Guns, Germs, and Steel"), 
            "Output should contain fourth book title");
    }
    
    @Test
    void testDisplayRentedBooks() {
        // Test the output of displayRentedBooks
        BookRentalSystem.addBooks();
        BookRentalSystem.rentBooks();
        BookRentalSystem.displayRentedBooks();
        
        String actualOutput = outContent.toString();
        
        // Check that the output contains expected strings
        assertTrue(actualOutput.contains("RENTED BOOKS"), 
            "Output should contain header");
        assertTrue(actualOutput.contains("The Lord of the Rings"), 
            "Output should contain first rented book");
        assertTrue(actualOutput.contains("The Tipping Point"), 
            "Output should contain second rented book");
        assertFalse(actualOutput.contains("To Kill a Mockingbird"), 
            "Output should not contain non-rented book");
        assertFalse(actualOutput.contains("Guns, Germs, and Steel"), 
            "Output should not contain non-rented book");
    }
    
    @Test
    void testNoRentedBooks() {
        // Test display when no books are rented
        BookRentalSystem.addBooks();
        BookRentalSystem.displayRentedBooks();
        
        String actualOutput = outContent.toString();
        
        assertTrue(actualOutput.contains("No books have been rented yet"), 
            "Output should indicate no books are rented");
    }
    
    @Test
    void testBookDetails() {
        // Test individual book properties
        BookRentalSystem.addBooks();
        
        Book firstBook = BookRentalSystem.library.get(0);
        assertEquals("The Lord of the Rings", firstBook.getTitle());
        assertEquals("J.R.R. Tolkien", firstBook.getAuthor());
        assertEquals(1954, firstBook.getYearPublished());
        assertFalse(firstBook.isRented(), "Book should not be rented initially");
        
        // Rent the book and check status
        firstBook.rent();
        assertTrue(firstBook.isRented(), "Book should be rented after calling rent()");
    }
}
*/
////////////////////////////////////////
////////////////////////////////////

//import java.util.ArrayList;
//
////Base Book class
//class Book {
// private String title;
// private String author;
// private int yearPublished;
// private boolean isRented;
// 
// // Constructor
// public Book(String title, String author, int yearPublished) {
//     this.title = title;
//     this.author = author;
//     this.yearPublished = yearPublished;
//     this.isRented = false;
// }
// 
// // Getter methods
// public String getTitle() {
//     return title;
// }
// 
// public String getAuthor() {
//     return author;
// }
// 
// public int getYearPublished() {
//     return yearPublished;
// }
// 
// public boolean isRented() {
//     return isRented;
// }
// 
// // Rent method
// public void rent() {
//     this.isRented = true;
// }
// 
// // Display book information
// public String getBookInfo() {
//     return title + " by " + author + " (" + yearPublished + ")";
// }
//}
//
////FictionBook class
//class FictionBook extends Book {
// public FictionBook(String title, String author, int yearPublished) {
//     super(title, author, yearPublished);
// }
//}
//
////NonFictionBook class
//class NonFictionBook extends Book {
// public NonFictionBook(String title, String author, int yearPublished) {
//     super(title, author, yearPublished);
// }
//}
//
////Main BookRentalSystem class
//public class BookRentalSystem {
// static ArrayList<Book> library = new ArrayList<>();
// 
// // Method to add a book to the library (polymorphic parameter)
// public static void addBook(Book book) {
//     library.add(book);
// }
// 
// // Method to add books to the library
// public static void addBooks() {
//     addBook(new FictionBook("The Lord of the Rings", "J.R.R. Tolkien", 1954));
//     addBook(new FictionBook("To Kill a Mockingbird", "Harper Lee", 1960));
//     addBook(new NonFictionBook("The Tipping Point", "M. Gladwell", 2000));
//     addBook(new NonFictionBook("Guns, Germs, and Steel", "Jared Diamond", 1997));
// }
// 
// // Method to rent a specific book (polymorphic parameter)
// public static void rentBook(Book book) {
//     if (book != null) {
//         book.rent();
//     }
// }
// 
// // Method to rent books
// public static void rentBooks() {
//     // Rent the first and third books (index 0 and 2)
//     if (library.size() > 0) {
//         rentBook(library.get(0));
//     }
//     if (library.size() > 2) {
//         rentBook(library.get(2));
//     }
// }
// 
// // Method to display a single book (polymorphic parameter)
// public static void displayBook(Book book) {
//     System.out.println(book.getTitle() + "\t" + book.getAuthor() + "\t" + book.getYearPublished());
// }
// 
// // Method to display all books in the library
// public static void displayAllBooks() {
//     for (Book book : library) {
//         displayBook(book);
//     }
// }
// 
// // Method to display only rented books
// public static void displayRentedBooks() {
//     System.out.println("Books rented:");
//     for (Book book : library) {
//         if (book.isRented()) {
//             displayBook(book);
//         }
//     }
// }
// 
// // Helper method to clear the library
// public static void clearLibrary() {
//     library.clear();
// }
// 
// // Helper method to get library size
// public static int getLibrarySize() {
//     return library.size();
// }
// 
// // Main method
// public static void main(String[] args) {
//     // Add books to the library
//     addBooks();
//     
//     // Display all books
//     displayAllBooks();
//     
//     // Rent some books
//     rentBooks();
//     
//     // Display only rented books
//     displayRentedBooks();
// }
//}

/* ========================================
* JUnit Test Class
* ========================================
* Save this as BookRentalSystemTest.java
* Make sure to add JUnit 5 to your project dependencies
*/

/*
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class BookRentalSystemTest {
 
 // ByteArrayOutputStream to capture printed output
 private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
 private final PrintStream originalOut = System.out;
 
 @BeforeEach
 void setup() {
     // Clear the library before each test
     BookRentalSystem.clearLibrary();
     // Redirect System.out to capture printed output
     outContent.reset();
     System.setOut(new PrintStream(outContent));
 }
 
 @Test
 void testAddBooks() {
     // Test that books are added correctly
     BookRentalSystem.addBooks();
     assertEquals(4, BookRentalSystem.getLibrarySize(), 
         "Library should contain 4 books after adding");
 }
 
 @Test
 void testClearLibrary() {
     // Add books and then clear
     BookRentalSystem.addBooks();
     BookRentalSystem.clearLibrary();
     assertEquals(0, BookRentalSystem.getLibrarySize(), 
         "Library should be empty after clearing");
 }
 
 @Test
 void testRentBooks() {
     // Add books and rent some
     BookRentalSystem.addBooks();
     BookRentalSystem.rentBooks();
     
     // Check that the first and third books are rented
     assertTrue(BookRentalSystem.library.get(0).isRented(), 
         "First book should be rented");
     assertFalse(BookRentalSystem.library.get(1).isRented(), 
         "Second book should not be rented");
     assertTrue(BookRentalSystem.library.get(2).isRented(), 
         "Third book should be rented");
     assertFalse(BookRentalSystem.library.get(3).isRented(), 
         "Fourth book should not be rented");
 }
 
 @DisplayName("Rent Books with Invalid Index")
@Order(5)
@Test
void testRentBooks_invalidIndexProvided_noBookIsRented() {
    System.out.println("Running Test Rent Books with Invalid Index");

    // Arrange
    BookRentalSytem.clearLibrary();
    BookRentalSytem.getLibrary().add(
            new FictionBook("1984", "George Orwell", 1949)
    );

    // Act & Assert
    assertThrows(IndexOutOfBoundsException.class, () -> {
        BookRentalSytem.getLibrary().get(5).rent(); // invalid index
    }, "Renting with an invalid index should throw IndexOutOfBoundsException");

    // Verify existing book is still not rented
    assertFalse(BookRentalSytem.getLibrary().get(0).isRented(),
            "Book should not be rented when invalid index is used");
}


 @Test
 void testBookInstanceTypes() {
     // Test that books are of correct types
     BookRentalSystem.addBooks();
     
     assertTrue(BookRentalSystem.library.get(0) instanceof FictionBook, 
         "First book should be FictionBook");
     assertTrue(BookRentalSystem.library.get(1) instanceof FictionBook, 
         "Second book should be FictionBook");
     assertTrue(BookRentalSystem.library.get(2) instanceof NonFictionBook, 
         "Third book should be NonFictionBook");
     assertTrue(BookRentalSystem.library.get(3) instanceof NonFictionBook, 
         "Fourth book should be NonFictionBook");
 }
 
 @Test
 void testDisplayAllBooks() {
     // Test the output of displayAllBooks
     BookRentalSystem.addBooks();
     BookRentalSystem.displayAllBooks();
     
     String actualOutput = outContent.toString();
     
     // Check that the output contains expected strings with tab separation
     assertTrue(actualOutput.contains("The Lord of the Rings\tJ.R.R. Tolkien\t1954"), 
         "Output should contain first book in correct format");
     assertTrue(actualOutput.contains("To Kill a Mockingbird\tHarper Lee\t1960"), 
         "Output should contain second book in correct format");
     assertTrue(actualOutput.contains("The Tipping Point\tM. Gladwell\t2000"), 
         "Output should contain third book in correct format");
     assertTrue(actualOutput.contains("Guns, Germs, and Steel\tJared Diamond\t1997"), 
         "Output should contain fourth book in correct format");
 }
 
 @Test
 void testDisplayRentedBooks() {
     // Test the output of displayRentedBooks
     BookRentalSystem.addBooks();
     BookRentalSystem.rentBooks();
     BookRentalSystem.displayRentedBooks();
     
     String actualOutput = outContent.toString();
     
     // Check that the output contains expected strings
     assertTrue(actualOutput.contains("Books rented:"), 
         "Output should contain header");
     assertTrue(actualOutput.contains("The Lord of the Rings\tJ.R.R. Tolkien\t1954"), 
         "Output should contain first rented book in correct format");
     assertTrue(actualOutput.contains("The Tipping Point\tM. Gladwell\t2000"), 
         "Output should contain second rented book in correct format");
     assertFalse(actualOutput.contains("To Kill a Mockingbird"), 
         "Output should not contain non-rented book");
     assertFalse(actualOutput.contains("Guns, Germs, and Steel"), 
         "Output should not contain non-rented book");
 }
 
 @Test
 void testNoRentedBooks() {
     // Test display when no books are rented
     BookRentalSystem.addBooks();
     BookRentalSystem.displayRentedBooks();
     
     String actualOutput = outContent.toString();
     
     assertTrue(actualOutput.contains("Books rented:"), 
         "Output should contain header even with no rented books");
 }
 
 @Test
 void testBookDetails() {
     // Test individual book properties
     BookRentalSystem.addBooks();
     
     Book firstBook = BookRentalSystem.library.get(0);
     assertEquals("The Lord of the Rings", firstBook.getTitle());
     assertEquals("J.R.R. Tolkien", firstBook.getAuthor());
     assertEquals(1954, firstBook.getYearPublished());
     assertFalse(firstBook.isRented(), "Book should not be rented initially");
     
     // Rent the book and check status
     firstBook.rent();
     assertTrue(firstBook.isRented(), "Book should be rented after calling rent()");
 }
}
*/



////
/*
import org.junit.jupiter.api.BeforeEach;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class BookRentalSystemTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setup() {
        // Clear the library before each test
        BookRentalSystem.clearLibrary();

        // Redirect System.out to capture printed output
        outContent.reset();
        System.setOut(new PrintStream(outContent));
    }

    @DisplayName("Display All Books")
    @Order(6)
    @Test
    void testDisplayAllBooks_addFictionAndNonFiction_correctOutputDisplayed() {
        System.out.println("Running Test Display All Books");

        // Arrange: add 1 fiction and 1 non-fiction book
        BookRentalSystem.library.add(
                new FictionBook("1984", "George Orwell", 1949)
        );
        BookRentalSystem.library.add(
                new NonFictionBook("Sapiens", "Yuval Noah Harari", 2011)
        );

        // Act: display all books (prints to System.out)
        BookRentalSystem.displayAllBooks();

        // Capture output
        String actualOutput = outContent.toString().trim();

        // Expected output format
        String expectedOutput =
                "1984\tGeorge Orwell\t1949" + System.lineSeparator() +
                "Sapiens\tYuval Noah Harari\t2011";

        // Assert: printed output matches expected
        assertEquals(expectedOutput, actualOutput,
                "Displayed books should match the added books");
    }
}

*/


/*
@DisplayName("Display All Books")
    @Order(6)
    @Test
    void testDisplayAllBooks_AddFictionAndNonFiction_ReturnTrue() {
        System.out.println("Running Test Display All Books");
        
        BookRentalSytem.getLibrary().add(new FictionBook("To Kill a Mockingbird", "Harper Lee", 1960));
        BookRentalSytem.getLibrary().add(new NonFictionBook("The Tipping Point", "M. Gladwell", 2000));
        
        BookRentalSytem.displayAllBooks();
        
        String actualOutput = outContent.toString().trim();
        String expectedOutput =
                "To Kill a Mockingbird\tHarper Lee\t1960" + 
                "The Tipping Point\tM. Gladwell\t2000";
        
        assertEquals(expectedOutput, actualOutput,
                "Displayed books must match the added books");
    }
    
    @DisplayName("Display Rented Books")
    @Order(7)
    @Test
    void testDisplayRentedBooks_rentOneBook_onlyRentedBookDisplayed() {
        System.out.println("Running Test Display Rented Books");

        // Arrange: add 1 fiction and 1 non-fiction book
        FictionBook fiction = new FictionBook("1984", "George Orwell", 1949);
        NonFictionBook nonFiction = new NonFictionBook("Sapiens", "Yuval Noah Harari", 2011);

        BookRentalSytem.getLibrary().add(fiction);
        BookRentalSytem.getLibrary().add(nonFiction);

        // Rent only the first book
        fiction.rent();

        // Act: display rented books (prints to System.out)
        BookRentalSytem.displayRentedBooks();

        // Capture output
        String actualOutput = outContent.toString().trim();

        // Expected output format
        String expectedOutput =
                "Books rented:" + System.lineSeparator() +
                "1984\tGeorge Orwell\t1949";

        // Assert: only rented book is displayed
        assertEquals(expectedOutput, actualOutput,
                "Displayed rented books should match the book(s) that are rented");
    }
    
    
     @Test
    void testDisplayRentedBooks_ShouldMatchExpectedRentedOutput() {
        // Test Case 6: Display all books
        BookRentalSystem.addBooks();
        BookRentalSystem.displayAllBooks();

        String actualOutput = outContent.toString();

        assertTrue(actualOutput.contains("The Lord of the Rings"),
                "Output should contain The Lord of the Rings");
        assertTrue(actualOutput.contains("To Kill a Mockingbird"),
                "Output should contain To Kill a Mockingbird");
        assertTrue(actualOutput.contains("The Tipping Point"),
                "Output should contain The Tipping Point");
        assertTrue(actualOutput.contains("Guns, Germs, and Steel"),
                "Output should contain Guns, Germs, and Steel");
    }
    @Test
    void testMainMethod_ShouldReturnVoid() {
           String[] args = {};
            BookRentalSystem.main(args);
    }
*/