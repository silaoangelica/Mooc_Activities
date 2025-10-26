package PointAverage;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Enter point totals, -1 stops:");

        Scanner scanner = new Scanner(System.in);
        Calculations calculations = new Calculations();
        UserInterface ui = new UserInterface(scanner, calculations);

        ui.start();
        ui.println();
    }
}
