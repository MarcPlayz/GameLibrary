

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameAddGenreTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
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
    @Test
    public void startsWithDefaultRatingHoursAndGenres()
    {
        assertEquals(0, game.getRating());
        assertEquals(0.0, game.getHours(), 0.0001);
        assertEquals("", game.getGenreTags());
    }
    
    @Test
    public void newGameHasZeroHours()
    {
        assertEquals(0.0, game.getHours());
    }
    
    // Marcs test 2
    @Test
    public void addingHoursMultipleTimesAccumulates()
    {
        game.addHours(1.5);
        game.addHours(2.0);
        assertEquals(3.5, game.getHours());
    }
}
