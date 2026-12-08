

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameAddGenreTest.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class GameTest
{
    Game game;
    
    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
         game = new Game("GTA");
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
    
    // Marcs test 1
    /**
     * Checks that a new game has a rating of 0, 0 hours played and no genres.
     */
    @Test
    public void startsWithDefaultRatingHoursAndGenres()
    {
        assertEquals(0, game.getRating());
        assertEquals(0.0, game.getHours(), 0.0001);
        assertEquals("", game.getGenreTags());
    }
    
    /**
     * Checks that a new game has 0 hours played.
     */
    @Test
    public void newGameHasZeroHours()
    {
        assertEquals(0.0, game.getHours());
    }
    
    // Marcs test 2
    /**
     * Checks that adding hours more than once adds them together.
     */
    @Test
    public void addingHoursMultipleTimesAccumulates()
    {
        game.addHours(1.5);
        game.addHours(2.0);
        assertEquals(3.5, game.getHours());
    }
}
