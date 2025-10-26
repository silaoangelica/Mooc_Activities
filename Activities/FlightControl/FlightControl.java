package FlightControl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FlightControl {

    private List<Airplane> airplanes;
    private List<Place> places;

    public FlightControl(){
        this.airplanes = new ArrayList<>();
        this.places = new ArrayList<>();
    }

    public void addAirplane(Airplane airplane){
        this.airplanes.add(airplane);
    }

    public void addPlace(Place place){
        this.places.add(place);
    }

    public void printAirplanes(){
        // rely on Airplane.toString()
        for(Airplane a: airplanes){
            System.out.println(a);
        }
    }

    public void printPlaces(){
        // rely on Place.printPlaceInfo()
        for(Place p: places){
            System.out.println(p.printPlaceInfo());
        }
    }

    private Airplane findAirplaneById(String id) {
        for (Airplane a : airplanes) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    /**
     * Asset control phase. Uses the provided Scanner (so only one Scanner is created
     * in the whole program — create it in Main and pass it here).
     */
    public void runAssetControlPhase(Scanner scanner){
        System.out.println("Airport Asset Control");
        while (true) {
            System.out.println("Choose an action:");
            System.out.println("[1] Add an airplane");
            System.out.println("[2] Add a flight");
            System.out.println("[x] Exit Airport Asset Control");
            System.out.print("> ");
            String input = scanner.nextLine();

            if(input.equals("x")){
                break;
            }

            if(input.equals("1")){
                System.out.print("Give the airplane id: ");
                String newAirplaneId = scanner.nextLine();
                System.out.print("Give the airplane capacity: ");
                int newAirplaneCapacity = Integer.valueOf(scanner.nextLine());
                Airplane newAirplane = new Airplane(newAirplaneId, newAirplaneCapacity);
                addAirplane(newAirplane);

            } else if(input.equals("2")){
                System.out.print("Give the airplane id: ");
                String airplaneIdString = scanner.nextLine();

                Airplane foundAirplane = findAirplaneById(airplaneIdString);

                if(foundAirplane == null){
                    System.out.println("Airplane not found, please add the airplanes first");
                    // loop continues
                } else {
                    System.out.print("Give the departure airport id: ");
                    String from = scanner.nextLine();
                    System.out.print("Give the target airport id: ");
                    String to = scanner.nextLine();
                    // assume Place has a constructor Place(Airplane, String, String)
                    Place flight = new Place(to, from, foundAirplane);
                    addPlace(flight);
                }
            } else {
                // invalid command -> ignore and loop again (sample just asks again)
            }
        }
    }

    /**
     * Flight control phase. Uses the same Scanner passed from Main.
     */
    public void runFlightControlPhase(Scanner scanner){
        System.out.println();
        System.out.println("Flight Control");
        while (true) {
            System.out.println("Choose an action:");
            System.out.println("[1] Print airplanes");
            System.out.println("[2] Print flights");
            System.out.println("[3] Print airplane details");
            System.out.println("[x] Quit");
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equals("x")) {
                break;
            }

            if (input.equals("1")) {
                printAirplanes();
            } else if (input.equals("2")) {
                printPlaces();
            } else if (input.equals("3")) {
                System.out.print("Give the airplane id: ");
                String id = scanner.nextLine();
                Airplane a = findAirplaneById(id);
                if (a != null) {
                    System.out.println(a);
                } // else: sample doesn't print an error, so we don't either
            } else {
                // invalid command: ignore and prompt again
            }
            System.out.println();
        }
    }
}
