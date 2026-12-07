import java.util.HashSet;

/**
 * Write a description of class RacingGame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SinglePlayerGame extends Game
{
    private int completionPercent;
    
    public SinglePlayerGame(String name) {
        super(name);
        type = "Singleplayer";
        completionPercent = 0;
    }
    
    public int getCompletionPercent() {
        return completionPercent;
    }
}