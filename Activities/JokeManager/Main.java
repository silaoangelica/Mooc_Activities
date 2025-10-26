package JokeManager;

import java.util.Scanner;

public class Main {
    
public static void main(String[] args) {
     // Here you can try out the combined functionality of your classes
             
    JokeList jokeList = new JokeList();
    Scanner scanner = new Scanner(System.in);


System.out.println("Drawing jokes:");
for (int i = 0; i < 5; i++) {
    System.out.println(jokeList.drawJoke());
}



    UserInterface userInterface = new UserInterface(jokeList, scanner);
    userInterface.start();
        
}
}
