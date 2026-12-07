import java.util.HashSet;

/**
 * Write a description of class RpgGame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiPlayerGame extends Game
{
    private int players = 0;
    
    public MultiPlayerGame(String name) {
        super(name);
        type = "Multiplayer";
        players = 1 + (int) (Math.random() * ((100 - 1) + 1));
    }
    
    public int getPlayers() {
        return players;
    }
}
