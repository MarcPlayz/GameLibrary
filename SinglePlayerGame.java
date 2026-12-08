import java.util.HashSet;

/**
 * A game played alone. It is a {@link Game} with a type of "Singleplayer"
 * that also tracks how much of the game has been completed.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class SinglePlayerGame extends Game
{
    private int completionPercent;
    
    /**
     * Creates a singleplayer game with the given name and a completion of 0%.
     *
     * @param name the title of the game
     */
    public SinglePlayerGame(String name) {
        super(name);
        type = "Singleplayer";
        completionPercent = 0;
    }
    
    /**
     * Returns how much of the game has been completed. It is 0 for a new game,
     * since nothing in the program changes it yet.
     *
     * @return the completion percentage
     */
    public int getCompletionPercent() {
        return completionPercent;
    }
}