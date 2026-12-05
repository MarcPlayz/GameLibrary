

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class UnitTestGameLibrary.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class UnitTestGameLibrary
{
    /**
     * Default constructor for test class UnitTestGameLibrary
     */
    public UnitTestGameLibrary()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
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

    @Test
    public void GameLibraryTest()
    {
        GameLibrary gameLibr1 = new GameLibrary();
    }

    @Test
    public void testGetter()
    {
        Game game1 = new Game("Cyberpunk");
        assertEquals("Cyberpunk", game1.getName());
        game1.setRating(5);
        assertEquals(5, game1.getRating());
    }
}


