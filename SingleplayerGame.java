    
/**
 * Write a description of class SingleplayerGame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SingleplayerGame extends Game
{
    private final int playerCount = 1;
    private Genre singleplayerGenre = Genre.SINGLEPLAYER;
    
    public SingleplayerGame(String name){
        super(name);
    }
}