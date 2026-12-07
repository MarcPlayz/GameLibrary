import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameLibrary
{
    private int numGames = 0;
    private HashSet<Game> library;

    private Scanner sc;

    public static void main(String[] args) {
        new GameLibrary().printMenu();
    }
    
    public GameLibrary() {
        library = new HashSet<>();
        sc = new Scanner(System.in);
    }

    public void addGame(Game game) {
        library.add(game);
        game.addGenre();
    }

    public void addNewGame() {
        System.out.println("Enter game title:");
        String name = sc.nextLine();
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
    
    public void printGameDetails() {
        System.out.println("What game would you like to list the details of?");
        String game = sc.nextLine();
        game = game.toString();
        boolean found = false;
        for (Game g : library) {
            if (g.getName().equals(game)) {
                found = true;
                System.out.println("Name: " + g.getName());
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

    public void endTask() {
        System.out.println("Press Enter to return to menu...");
        sc.nextLine();
        printMenu();
    }
    
    public HashSet<Game> getLibrary(){
        return library;
    }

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