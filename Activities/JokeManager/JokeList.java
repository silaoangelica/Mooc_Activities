package JokeManager;

import java.util.ArrayList;
import java.util.Random;

public class JokeList {
    
    private ArrayList<String> jokes;
    private final Random random = new Random(); // Reused instance

    //constructor
    //no need for parameter since input will be coming from userinterface.java
    public JokeList(){
        this.jokes = new ArrayList<>();
    }

    //add a joke on the array
    public void add(String jokesLine){
        jokes.add(jokesLine);
    }

    //list the joke
    public void list(){

        if(jokes.isEmpty()){
            System.out.println("No jokes added. Please add");
        }

       for (int i = 0; i < jokes.size(); i++) {
        System.out.println(jokes.get(i));
       }
    }

    //remove the joke based on index used on userinterface file
    public void remove(int number){

        System.out.println("Please enter joke index to remove.");
       
        if (number < 0 && number >= jokes.size()){
            jokes.remove(number-1);
        } else{
            System.out.println("Invalid index number");
        }

    }

    //draw random joke
      public String drawJoke() {
        if (jokes.isEmpty()) {
            return "No jokes added. Please add.";
        }
        int index = random.nextInt(jokes.size());
        return jokes.get(index);
    }
    
    //print all jokes
    public void printJokes(){
        for (String joke : jokes){
            System.out.println(joke);
        }
    }
}
