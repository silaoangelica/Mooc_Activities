package JokeManager;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    private JokeList jokeList;
    private Scanner scanner;

    public UserInterface(JokeList jokeList, Scanner scanner){
        this.jokeList = jokeList;
        this.scanner = scanner;
    }

    //commands here
    public void add(){
        System.out.println("Add a joke");
        String title = scanner.nextLine();
        jokeList.add(title);
    }

    //list the jokes
     public void list(){
        jokeList.list();
    }

    //remove a joke
    private void remove() {
        System.out.print("Which one is removed? ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        //this part passes the number to the jokelist.java
        //jokelist. java is actually doing the removal here
        jokeList.remove(id);
    }

    //draw
    private void draw(){
        jokeList.drawJoke();
    }

      //commands of each action 
    public void start(){

        while (true) {

            System.out.print("Command: ");
            String command = scanner.nextLine();

            //if add, add a book
            if(command.equalsIgnoreCase("add")){
                add();
            }
            //if list, show all books
            else if(command.equalsIgnoreCase("list")){
                list();
            } 
            //remove jokes based on index provided
            else if(command.equalsIgnoreCase("remove")){
                remove();
            } 
             else if(command.equalsIgnoreCase("draw")){
                draw();
            } 
            else{
                System.out.println("invalid command");
            }
            
            
        }

    } 
    
}
