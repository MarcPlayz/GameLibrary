import java.util.HashSet;
import java.util.Scanner;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameLibrary
{
    private int numGames = 0;
    private double libraryValue = 0.0;
    private HashSet<Game> library;

    private Scanner sc;

    public GameLibrary() {
        library = new HashSet<>();
        sc = new Scanner(System.in);
        printMenu();
    }

    public void addGame(Game game) {
        library.add(game);
        game.addGenre();
    }

    public void addNewGame() {
        System.out.println("Enter game title:");
        String name = sc.nextLine();
        System.out.println("What kind of game is " + name + "?");
        System.out.println("Racing");
        System.out.println("RPG");
        System.out.println("None of the above");
        String type = sc.nextLine().toLowerCase();
        switch (type) {
            case "none of the above":
                addGame(new Game(name));
                break;
            case "racing":
                addGame(new RacingGame(name));
                break;
            case "rpg":
                addGame(new RpgGame(name));
                break;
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
        System.out.println("What game would you like to print the details of?");
        String game = sc.nextLine();
        game = game.toString();
        for (Game g : library) {
            if (g.getName().equals(game)) {
                System.out.println("Name: " + g.getName());
                System.out.println("Tags: " + g.getGenreTags());
                System.out.println("Rating: " + g.getRating());
            }
        }
        endTask();
    }

    public void printMenu() {
        boolean exit = false;

        System.out.println("1. Print library details");
        System.out.println("2. List all games");
        System.out.println("3. List games by genre, platform, age ratings");
        System.out.println("4. List top-rated games");
        System.out.println("5. Print game details");
        System.out.println("6. Rate a game");
        System.out.println("7. Start a game session");
        System.out.println("8. Print game session log");
        System.out.println("9. Add your own game");
        System.out.println("0. EXIT");

        while (!exit) {
            switch (sc.nextLine()){
                case "1":
                    
                    break;
                case "2":
                    listAllGames();
                    break;    
                case "3":
                    
                    break;
                case "4":
                    
                    break;
                case "5":
                    printGameDetails();
                    break;
                case "6":
                    
                    break;
                case "7":
                    
                    break;
                case "8":
                    
                    break;

                case "9":
                    
                    addNewGame();
                    break;
                case "0":
                    exit = true;
                    break;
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
}