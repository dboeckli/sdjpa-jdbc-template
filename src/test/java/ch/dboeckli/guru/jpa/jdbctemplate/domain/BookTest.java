package ch.dboeckli.guru.jpa.jdbctemplate.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookTest {

    @Test
    void testBookConstructorAndGetters() {
        String title = "Test Book";
        String isbn = "1234567890";
        String publisher = "Test Publisher";

        Book book = new Book(title, isbn, publisher);

        assertEquals(title, book.getTitle());
        assertEquals(isbn, book.getIsbn());
        assertEquals(publisher, book.getPublisher());
    }

    @Test
    void testBookEquality() {
        Book book1 = new Book("Book 1", "ISBN1", "Publisher 1");
        Book book2 = new Book("Book 1", "ISBN1", "Publisher 1");
        Book book3 = new Book("Book 2", "ISBN2", "Publisher 2");

        book1.setId(1L);
        book2.setId(1L);
        book3.setId(2L);

        assertEquals(book1, book2);
        assertNotEquals(book1, book3);
    }

    @Test
    void testBookHashCode() {
        Book book1 = new Book("Book 1", "ISBN1", "Publisher 1");
        Book book2 = new Book("Book 1", "ISBN1", "Publisher 1");

        book1.setId(1L);
        book2.setId(1L);

        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    void testBookEqualityWithSameInstance() {
        Book book = new Book("Book 1", "ISBN1", "Publisher 1");
        Book alias = book;
        book.setId(1L);

        assertTrue(book.equals(alias));
    }

    @Test
    void testBookEqualityWithNull() {
        Book book = new Book("Book 1", "ISBN1", "Publisher 1");

        assertFalse(book.equals(null));
    }

    @Test
    void testBookEqualityWithDifferentType() {
        Book book = new Book("Book 1", "ISBN1", "Publisher 1");

        assertFalse(book.equals("not a book"));
    }

    @Test
    void testBookEqualityWithNullIds() {
        Book book1 = new Book("Book 1", "ISBN1", "Publisher 1");
        Book book2 = new Book("Book 2", "ISBN2", "Publisher 2");

        assertEquals(book1, book2);

        book2.setId(2L);
        assertNotEquals(book1, book2);
    }

    @Test
    void testBookHashCodeWithNullId() {
        assertEquals(0, new Book("Book 1", "ISBN1", "Publisher 1").hashCode());
    }

}