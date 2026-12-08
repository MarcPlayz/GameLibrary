

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;

/**
 * The test class GenreTest.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class GenreTest
{
    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    // Peters test 2
    /**
     * Checks that the Genre enum contains all the expected genres.
     */
    @Test
    public void containsAllExpectedGenres()
    {
        List<Genre> genres = Arrays.asList(Genre.values());
        assertTrue(genres.contains(Genre.ACTION));
        assertTrue(genres.contains(Genre.ADVENTURE));
        assertTrue(genres.contains(Genre.HORROR));
        assertTrue(genres.contains(Genre.SPORTS));
        assertTrue(genres.contains(Genre.SANDBOX));
        assertTrue(genres.contains(Genre.STRATEGY));
        assertTrue(genres.contains(Genre.SURVIVAL));
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
}