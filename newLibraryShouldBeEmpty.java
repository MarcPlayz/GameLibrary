

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class newLibraryShouldBeEmpty.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class newLibraryShouldBeEmpty
{
    // Diegos unit test 1
    @Test
    public void newLibraryShouldBeEmpty()
    {
        GameLibrary g = new GameLibrary();
        assertEquals(0, g.getLibrary().size());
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