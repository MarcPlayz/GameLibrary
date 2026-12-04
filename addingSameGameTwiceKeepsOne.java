

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class addingSameGameTwiceKeepsOne.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class addingSameGameTwiceKeepsOne
{
    // Peters unit test 1
    @Test
    public void addingSameGameTwiceKeepsOne()
    {
        GameLibrary g = new GameLibrary();
        Game game = new Game("Cyberpunk 2077");
        g.addGame(game);
        g.addGame(game);
        assertEquals(1, g.getLibrary().size());
        System.out.println(g.getLibrary().size());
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