import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
/**
 * A game in the user's library. It stores the game's name, rating (0 to 5),
 * hours played, genres and type (Singleplayer or Multiplayer, set by the subclasses).
 * Use {@link SinglePlayerGame} or {@link MultiPlayerGame} for the specific game types.
 *
 * @author Marc, Peter and Diego
 * @version 2026-12-7
 */
public class Game{
    protected String name;
    protected int rating;
    protected HashSet <Genre> genreTags;
    protected Genre genre;
    protected double hours;
    protected String type;
    
    /**
     * Creates a game with the given name, a rating of 0, 0 hours played and no genres.
     *
     * @param name the title of the game
     */
    public Game(String name) {
        this.name = name;
        this.rating = 0;
        this.hours = 0;
        genreTags = new HashSet<>();
    }
    
    /**
     * Asks the user (y/n) whether to add a genre to this game. If they answer "y", the available
     * genres are listed and the genre they type is added, then the user is asked again so they can
     * add more. Answering "n" stops, and any other answer is rejected and asked again.
     * Genres that are not handled in the prompt (such as SANDBOX) are not added.
     */
    public void addGenre(){
        Scanner scanner = new Scanner(System.in);
        if (genreTags.isEmpty()) {
            System.out.println("Would you like to add a genre to the game? (y/n)");
        }
        else {
            System.out.println("Would you like to add another genre? (y/n)");
        }

        boolean adding = true;
        while (adding) {
            String answer = scanner.nextLine();
            if(answer.equalsIgnoreCase("y")){
                System.out.println("Here is a list of current genres to add:");
                for(Genre genre : genre.values()){
                    System.out.println(genre);
                }
                answer = scanner.nextLine();
                switch(answer.toUpperCase()){
                    case "ACTION":
                        genreTags.add(genre.ACTION);
                        System.out.println("You have added action to " + getName());
                        addGenre();
                        break;
                    case "ADVENTURE":
                        genreTags.add(genre.ADVENTURE);
                        System.out.println("You have added adventure to " + getName());
                        addGenre();
                        break;
                    case "HORROR":
                        genreTags.add(genre.HORROR);
                        System.out.println("You have added horror to " + getName());
                        addGenre();
                        break;
                    case "SURVIVAL":
                        genreTags.add(genre.SURVIVAL);
                        System.out.println("You have added survival to " + getName());
                        addGenre();
                        break;
                    case "SPORTS":
                        genreTags.add(genre.SPORTS);
                        System.out.println("You have added survival to " + getName());
                        addGenre();
                        break;  
                    case "STRATEGY":
                        genreTags.add(genre.STRATEGY);
                        System.out.println("You have added survival to " + getName());
                        addGenre();
                        break;
                }
                adding = false;
                break;
            }
            else if (answer.equalsIgnoreCase("n")){
                adding = false;
                break;
            }
            else {
                System.out.println("Invalid answer. Enter y/n");
                continue;
            }
        }
    }

    /**
     * Adds a genre to this game without asking the user.
     *
     * @param newGenre the genre to add
     */
    public void addGenre(Genre newGenre) {
        genreTags.add(newGenre);
    }

    public String getName(){
        return name;
    }

    public int getRating(){
        return rating;
    }

    public void setRating(int rating){
        this.rating = rating;
    }

    public void addHours(double hours){
        this.hours += hours;
    }

    public double getHours() {
        return hours;
    }
    
    public String getType() {
        return type;
    }

    public String getGenreTags() {
        Iterator<Genre> it = genreTags.iterator();
        String t = "";
        while (it.hasNext()) {
            Genre g = it.next();
            t = t + g;
            if (it.hasNext()) {
                t = t + ", ";
            }
        }
        return t;
    }
}