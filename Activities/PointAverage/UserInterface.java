package PointAverage;

import java.util.Scanner;

public class UserInterface {
    
    private Scanner scanner;
    private Calculations calculations;

    //constructor, you need to pass on the scanner and calculation data to main.java
    public UserInterface(Scanner scanner, Calculations calculations){
        this.scanner = scanner;
        this.calculations = calculations;
    }

    //start the program
    public void start(){

        //once you trigger this, you will ask user for input

        while (true) {
            int input = Integer.valueOf(scanner.nextLine());

            if(input == -1){
                break;
            }

            calculations.addGrade(input);
        }
    }
    
    //show the result 
    public void println(){
        System.out.println("Point average (all): " + calculations.getAverage());
    }

}
