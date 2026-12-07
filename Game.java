import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game{
    protected String name;
    protected int rating;
    protected HashSet <Genre> genreTags;
    protected Genre genre;
    protected double hours;
    protected String type;
    
    public Game(String name) {
        this.name = name;
        this.rating = 0;
        this.hours = 0;
        genreTags = new HashSet<>();
    }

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