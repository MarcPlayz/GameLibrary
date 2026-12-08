

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class addingTwoGamesShouldGiveSizeTwo.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class addingTwoGamesShouldGiveSizeTwo
{
    // Diegos unit test 2
    /**
     * Checks that adding two different games to the library gives a size of 2.
     */
    @Test
    public void addingTwoGamesShouldGiveSizeTwo()
    {
       GameLibrary g = new GameLibrary();
       g.getLibrary().add(new Game("GTA"));
       g.getLibrary().add(new Game("Zelda"));
       assertEquals(2, g.getLibrary().size());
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