//package csd230.s26.lab1.repositories;
//
//import com.github.javafaker.Faker;
//import csd230.s26.lab1.entities.BookEntity;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // Use real MySQL, not H2
//@Transactional(propagation = Propagation.NOT_SUPPORTED) // Don't rollback so data persists for inspection
//class ProductRepositoryTest {
//
//    @Autowired
//    private BookRepository bookRepository;
//
//    @Test
//    void testSaveAndRetrieveBook() {
//        Faker faker = new Faker();
//
//        // 1. Create a fake book
//        BookEntity book = new BookEntity(
//                faker.book().author(),
//                faker.book().title(),
//                29.99,
//                10
//        );
//
//        // 2. Save to database
//        bookRepository.save(book);
//        Long savedId = book.getId();
//        assertNotNull(savedId, "ID should be generated upon saving");
//
//        // 3. Retrieve and Verify
//        BookEntity foundBook = bookRepository.findById(savedId).orElseThrow();
//        assertEquals(book.getTitle(), foundBook.getTitle());
//        assertEquals(book.getAuthor(), foundBook.getAuthor());
//
//        System.out.println("Successfully verified book: " + foundBook.getTitle());
//    }
//}
//
