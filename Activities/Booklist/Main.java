package Booklist;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
          // Here you can try out the combined functionality of your classes
         
         Booklist booklist = new Booklist();
         Scanner scanner = new Scanner(System.in);

         UserInterface userInterface = new UserInterface(booklist, scanner);
         userInterface.start();
        
    }
}
