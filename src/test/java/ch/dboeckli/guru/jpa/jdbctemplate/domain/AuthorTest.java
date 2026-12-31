package ch.dboeckli.guru.jpa.jdbctemplate.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {

    @Test
    void testAuthorSettersAndGetters() {
        Author author = new Author();

        author.setId(1L);
        author.setFirstName("John");
        author.setLastName("Doe");

        assertEquals(1L, author.getId());
        assertEquals("John", author.getFirstName());
        assertEquals("Doe", author.getLastName());
    }

    @Test
    void testAuthorEquality() {
        Author author1 = new Author();
        Author author2 = new Author();
        Author author3 = new Author();

        author1.setId(1L);
        author2.setId(1L);
        author3.setId(2L);

        assertEquals(author1, author2);
        assertNotEquals(author1, author3);
    }

    @Test
    void testAuthorHashCode() {
        Author author1 = new Author();
        Author author2 = new Author();

        author1.setId(1L);
        author2.setId(1L);

        assertEquals(author1.hashCode(), author2.hashCode());
    }

    @Test
    void testAuthorEqualityWithNullId() {
        Author author1 = new Author();
        Author author2 = new Author();

        assertEquals(author1, author2);

        author1.setId(1L);
        assertNotEquals(author1, author2);
    }

    @Test
    void testAuthorEqualityWithSameInstance() {
        Author author = new Author();
        Author alias = author;
        author.setId(1L);

        assertTrue(author.equals(alias));
    }

    @Test
    void testAuthorEqualityWithNull() {
        Author author = new Author();

        assertFalse(author.equals(null));
    }

    @Test
    void testAuthorEqualityWithDifferentType() {
        Author author = new Author();

        assertFalse(author.equals("not an author"));
    }

    @Test
    void testAuthorEqualityWithOneNullId() {
        Author author1 = new Author();
        Author author2 = new Author();
        author1.setId(1L);

        assertNotEquals(author1, author2);
        assertNotEquals(author2, author1);
    }

    @Test
    void testAuthorHashCodeWithNullId() {
        assertEquals(0, new Author().hashCode());
    }

}