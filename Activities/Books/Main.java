package Books;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
    
    
        Scanner scanner = new Scanner(System.in);
       

        ArrayList<Books> book = new ArrayList<>();

        while(true){

            //ask user for the new book (name and title)
             //book name
            System.out.println("Book title?");
            String userBookNameInput = scanner.nextLine();

            //stop if user entered null
            if(userBookNameInput.isEmpty()){
                break;
            } 

            //book year
            System.out.println("Book year?");
            int userBookYearInput = Integer.valueOf(scanner.nextLine());

            //create a new book and add it to the list
           Books newBooks = new Books(userBookNameInput, userBookYearInput);
           book.add(newBooks);

        }
        
       //loop through the list
       for(Books b : book){
        System.out.println(b);
       }
    }
}
