import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

/**
 * Write a description of class Library here.
 *
 * @author Marc, Diego, Peter
 * @version 2026-12-7
 */
public class GameLibrary
{
    private int numGames = 0;
    private HashSet<Game> library;

    private Scanner sc;

    /**
     * Entry point of the program. Creates an empty game library and shows the main menu.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        GameLibrary gl = new GameLibrary();
        gl.addStarterGames();
        gl.printMenu();
    }

    /**
     * Creates an empty game library and prepares a Scanner to read user input from the console.
     */
    public GameLibrary() {
        library = new HashSet<>();
        sc = new Scanner(System.in);
    }

    /**
     * Adds a few example games to the library. Called from main so that
     * a new GameLibrary used in the unit tests starts empty.
     */
    public void addStarterGames() {
        addStarter(new SinglePlayerGame("GTA 6"), Genre.ACTION, Genre.ADVENTURE);
        addStarter(new SinglePlayerGame("Zelda"), Genre.ADVENTURE, Genre.ACTION);
        addStarter(new SinglePlayerGame("Cyberpunk"), Genre.ACTION, Genre.ADVENTURE);
        addStarter(new MultiPlayerGame("Call of Duty"), Genre.SHOOTER);
        addStarter(new MultiPlayerGame("Fortnite"), Genre.ACTION, Genre.SURVIVAL);
        addStarter(new MultiPlayerGame("Rocket League"), Genre.SPORTS);
    }

    /**
     * Adds a game with the given genres to the library without asking the user,
     * and gives the game a random rating.
     *
     * @param game the game to add
     * @param genres the genres to tag the game with
     */
    private void addStarter(Game game, Genre... genres) {
        for (Genre g : genres) {
            game.addGenre(g);
        }
        library.add(game);
        Random rand = new Random();
        game.setRating(rand.nextInt(6));
    }

    /**
     * Adds a game to the library, then prompts the user to assign genres to it.
     * Since the library is a set, adding a game that is already present does not create a duplicate.
     *
     * @param game the game to add to the library
     */
    public void addGame(Game game) {
        library.add(game);
        game.addGenre();
    }

    /**
     * Asks the user for a game title and whether it is singleplayer or multiplayer,
     * creates the matching game type and adds it to the library.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void addNewGame() {
        System.out.println("Enter game title:");
        String name = sc.nextLine();
        // Checks if the game exists already
        for (Game g : library) {
            if (g.getName().equalsIgnoreCase(name)) {
                System.out.println("Game already exists");
                endTask();
                return;
            }
        }
        System.out.println("What kind of game is " + name + "?");
        System.out.println("Singleplayer");
        System.out.println("Multiplayer");

        boolean valid = false;
        while(!valid){
            String type = sc.nextLine().toLowerCase();
            switch (type) {
                case "singleplayer":
                    addGame(new SinglePlayerGame(name));
                    valid = true;
                    break;
                case "multiplayer":
                    addGame(new MultiPlayerGame(name));
                    valid = true;
                    break;
                default:
                    System.out.println("Invalid entry. Try again.");
                    continue;
            }
        }
        System.out.println(name + " has been added to your library!");
        endTask();
    }

    /**
     * Prints the name of every game in the library, or a message if the library is empty.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void listAllGames() {
        if (library.size() == 0) {
            System.out.println("You have no games in your library!");
        }
        else {
            for (Game g : library) {
                System.out.println(g.getName());
            }
        }
        endTask();
    }

    /**
     * Asks the user for a game name and prints that game's name, type, rating, genres and hours played.
     * Prints "Game does not exist" if no game in the library has that name.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void printGameDetails() {
        System.out.println("What game would you like to list the details of?");
        String game = sc.nextLine();
        game = game.toString();
        boolean found = false;
        for (Game g : library) {
            if (g.getName().equals(game)) {
                found = true;
                System.out.println("Name: " + g.getName());
                System.out.println("Type: " + g.getType());
                System.out.println("Rating: " + g.getRating());
                System.out.println("Genres: " + g.getGenreTags());
                System.out.println("Hours played: " + g.getHours());
            }
        }
        if (!found) {
            System.out.println("Game does not exist");
        }
        endTask();
    }

    /**
     * Prints the main menu, reads the user's choice and runs the matching action:
     * add a game, list games, show game or library details, show top-rated games,
     * rate a game or record a game session. Entering "0" exits the menu.
     */
    public void printMenu() {
        boolean exit = false;

        System.out.println("1. Add game");
        System.out.println("2. List all games");
        System.out.println("3. List game details");
        System.out.println("4. List library details");
        System.out.println("5. List Top-rated games");
        System.out.println("6. Rate a game");
        System.out.println("7. Record a game session");
        System.out.println("0. EXIT");

        while (!exit) {
            String option = sc.nextLine().toLowerCase();
            switch (option){
                case "1":
                    addNewGame();
                    break;
                case "2":
                    listAllGames();
                    break;    
                case "3":
                    printGameDetails();
                    break;
                case "4":
                    listLibraryDetails();
                    break;
                case "5":
                    printTopRated();
                    break;
                case "6":
                    gameRating();
                    break;
                case "7":
                    recordGameSession();
                    break;
                case "0":
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid entry. Try again.");
                    continue;
            }
            return;
        }
    }

    /**
     * Pauses until the user presses Enter, then shows the main menu again.
     * Called at the end of each menu action.
     */
    public void endTask() {
        System.out.println("Press Enter to return to menu...");
        sc.nextLine();
        printMenu();
    }

    /**
     * Returns the set of games stored in this library.
     *
     * @return the library's games
     */
    public HashSet<Game> getLibrary(){
        return library;
    }

    /**
     * Asks the user for a game name and a rating, then saves the rating on that game.
     * The rating must be a whole number from 0 to 5; otherwise the user is asked again.
     * Prints "Game does not exist" if no game in the library has that name.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void gameRating(){
        System.out.println("What game would you like to rate?");
        String name = sc.nextLine();
        boolean found = false;
        for(Game g : library) {
            if(g.getName().equals(name)) {
                found = true;
                System.out.println("What would you like to rate it?");
                while (found) {
                    int rating = sc.nextInt();
                    if (rating >= 0 && rating <= 5){
                        g.setRating(rating);
                        System.out.println("You reviewed " + g.getName() + " a " + rating);
                        break;
                    }
                    else if (rating < 0 || rating > 5) {
                        System.out.println("Error: input a valid rating from 0 to 5");
                        continue;
                    }
                }
            }
        }
        if (!found) {
            System.out.println("Game does not exist");
        }
        endTask();
    }

    /**
     * Asks the user which game they played and for how many hours, then adds the hours to
     * that game's total. The hours must be greater than 0; otherwise the user is asked again.
     * Prints "Game does not exist" if no game in the library has that name.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void recordGameSession() {
        System.out.println("What game did you play?");
        String name = sc.nextLine();
        boolean found = false;
        for (Game g : library) {
            if (g.getName().equals(name)) {
                found = true;
                System.out.println("How many hours did you play?");
                while (found) {
                    double hours = sc.nextDouble();
                    if (hours > 0){
                        g.addHours(hours);
                        System.out.println("You added " + hours + " hours to " + g.getName());
                        break;
                    }
                    else if (hours <= 0) {
                        System.out.println("Error: input an amount above 0");
                        continue;
                    }
                }
            }
        }
        if (!found) {
            System.out.println("Game does not exist");
        }
        endTask();
    }

    /**
     * Prints every game's name and rating, sorted from the highest rating to the lowest.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void printTopRated() {
        Game[] games = library.toArray(new Game[0]);
        Arrays.sort(games, Comparator.comparingInt(Game::getRating).reversed());
        for (Game g : games) {
            System.out.println(g.getName());
            System.out.println(g.getRating());
            System.out.println();
        }
        endTask();
    }

    /**
     * Prints the name, rating, genres and hours played of every game in the library.
     * Afterwards, waits for the user to press Enter and returns to the menu.
     */
    public void listLibraryDetails() {
        for (Game g : library) {
            System.out.println("Name: " + g.getName());
            System.out.println("Rating: " + g.getRating());
            System.out.println("Genres: " + g.getGenreTags());
            System.out.println("Hours played: " + g.getHours());
            System.out.println();
        }
        endTask();
    }
}