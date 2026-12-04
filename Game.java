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
    protected String[] tags;
    protected double price;
    protected HashSet <Genre> genreTags;
    protected Genre genre;
    protected double hours;
    public Game(String name) {
        this.name = name;
        //this.tags = tags;
        this.rating = 0;
        this.hours = 0;
        genreTags = new HashSet<>();
    }

    public void addGenre(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to add a genre to the game (y/n)?");
        String answer = scanner.nextLine();
        
        boolean correct = false;
        while(!correct){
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
                    addAnotherGenre();
                    break;
                case "ADVENTURE":
                    genreTags.add(genre.ADVENTURE);
                    System.out.println("You have added adventure to " + getName());
                    addAnotherGenre();
                    break;
                case "HORROR":
                    genreTags.add(genre.HORROR);
                    System.out.println("You have added horror to " + getName());
                    addAnotherGenre();
                    break;
                case "SURVIVAL":
                    genreTags.add(genre.SURVIVAL);
                    System.out.println("You have added survival to " + getName());
                    addAnotherGenre();
                    break;
                case "SPORTS":
                    genreTags.add(genre.SPORTS);
                    System.out.println("You have added survival to " + getName());
                    addAnotherGenre();
                    break;  
                case "STRATEGY":
                    genreTags.add(genre.STRATEGY);
                    System.out.println("You have added survival to " + getName());
                    addAnotherGenre();
                    break;
            }
                correct = true;
            }
            else if (answer.equalsIgnoreCase("n")){
                correct = true;
                return;
            }
            else{
                continue;
            }
        }
        
        // if(answer.equalsIgnoreCase("yes")){
            // System.out.println("Here is a list of current genres to add:");
            // for(Genre genre : genre.values()){
                // System.out.println(genre);
            // }
            // answer = scanner.nextLine();
            // switch(answer.toUpperCase()){
                // case "ACTION":
                    // genreTags.add(genre.ACTION);
                    // System.out.println("You have added action to " + getName());
                    // addGenre();
                    // break;
                // case "ADVENTURE":
                    // genreTags.add(genre.ADVENTURE);
                    // System.out.println("You have added adventure to " + getName());
                    // addGenre();
                    // break;
                // case "HORROR":
                    // genreTags.add(genre.HORROR);
                    // System.out.println("You have added horror to " + getName());
                    // addGenre();
                    // break;
                // case "SURVIVAL":
                    // genreTags.add(genre.SURVIVAL);
                    // System.out.println("You have added survival to " + getName());
                    // addGenre();
                    // break;
                // case "SPORTS":
                    // genreTags.add(genre.SPORTS);
                    // System.out.println("You have added survival to " + getName());
                    // addGenre();
                    // break;  
                // case "STRATEGY":
                    // genreTags.add(genre.STRATEGY);
                    // System.out.println("You have added survival to " + getName());
                    // addGenre();
                    // break;
            // }
        // }
    }
    
    public void addAnotherGenre(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to add another genre (y/n)?");
        String answer = scanner.nextLine();
        boolean correct = false;
        while(!correct){
            if(answer.equalsIgnoreCase("y")){
                addGenre();
                correct = true;
            }
            else if (answer.equalsIgnoreCase("n")){
                correct = true;
                return;
            }
            else{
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