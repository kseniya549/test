import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;


import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    //private Book book;


    @Test
    @DisplayName("Больше 500 страниц")
    public void testIsBig_pagesGreaterThan500_returnsTrue() {
        // given:
        Book book = new Book("War and Peace", 1869, "Tolstoy", 1225);

        // when:
        boolean result = book.isBig();

        // then:
        assertTrue(result);
    }

    @Test
    @DisplayName("Меньше или равно 500")
    public void testIsBig_pagesLessThanOrEqualTo500_returnsFalse() {
        // given:
        Book book = new Book("The Little Prince", 1943, "Saint-Exupéry", 96);

        // when:
        boolean result = book.isBig();

        // then:
        assertFalse(result);
    }

    @Test
    public void testMatches_queryInAuthor_returnsTrue() {
        Book book = new Book("Fahrenheit 451", 1953, "Ray Bradbury", 256);

        boolean result = book.matches("Ray","Fahrenheit 451");

        assertTrue(result);
    }


    @Test
    public void testIsBig_pages600_returnsTrue() {
        Book book = new Book("Dune", 1965, "Frank Herbert", 600);
        assertThat(book.isBig(), is(true));
    }

    @Test
    public void testIsBig_pages500_returnsFalse() {
        Book book = new Book("Animal Farm", 1945, "George Orwell", 500);
        assertThat(book.isBig(), is(false));
    }




}
