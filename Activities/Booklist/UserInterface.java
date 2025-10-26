package Booklist;

import java.util.Scanner;

public class UserInterface {
    
    private Booklist booklist;
    private Scanner scanner;

    public UserInterface(Booklist booklist, Scanner scanner){
        this.booklist = booklist;
        this.scanner = scanner;
    }


    //commands here;

    //add a book, user will input the name of the book then call the public void add on booklist.java
    public void add(){
        System.out.println("Add a book: ");
        String title = scanner.nextLine();
        booklist.add(title);
    }

    //list a book
    public void list(){
        booklist.list();
    }

    //remove a book
    private void remove() {
        System.out.print("Which one is removed? ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        //this part passes the number to the booklist.java
        //booklist. java is actually doing the removal here
        booklist.remove(id);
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
            //remove books based on index provided
            else if(command.equalsIgnoreCase("remove")){
                remove();
            } 
            else{
                System.out.println("invalid command");
            }
            
            
        }

    } 


}
