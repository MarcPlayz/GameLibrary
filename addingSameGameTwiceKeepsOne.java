

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class addingSameGameTwiceKeepsOne.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class addingSameGameTwiceKeepsOne
{
    // Peters unit test 1
    /**
     * Checks that adding the same game object to the library twice leaves only one copy.
     */
    @Test
    public void addingSameGameTwiceKeepsOne()
    {
        GameLibrary g = new GameLibrary();
        Game game = new Game("Cyberpunk 2077");
        g.getLibrary().add(game);
        g.getLibrary().add(game);
        assertEquals(1, g.getLibrary().size());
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
}