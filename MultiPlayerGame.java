import java.util.HashSet;

/**
 * A game played with other people. It is a {@link Game} with a type of "Multiplayer"
 * that also stores the number of players.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class MultiPlayerGame extends Game
{
    private int players = 0;
    
    /**
     * Creates a multiplayer game with the given name. The number of players is set to
     * a random number from 1 to 100.
     *
     * @param name the title of the game
     */
    public MultiPlayerGame(String name) {
        super(name);
        type = "Multiplayer";
        players = 1 + (int) (Math.random() * ((100 - 1) + 1));
    }
    
    /**
     * Returns the number of players of this game.
     *
     * @return the number of players
     */
    public int getPlayers() {
        return players;
    }
}
