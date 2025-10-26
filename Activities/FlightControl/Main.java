package FlightControl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // only one Scanner in the program
        FlightControl fc = new FlightControl();

        // Asset control phase
        fc.runAssetControlPhase(scanner);

        // Flight control phase
        fc.runFlightControlPhase(scanner);

        scanner.close();
    }
}
