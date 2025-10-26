package MoreOfHashCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VehicleRegistry {
       private final HashMap<LicensePlate, String> registry;

    public VehicleRegistry() {
        registry = new HashMap<>();
    }

    public boolean add(LicensePlate licensePlate, String owner) {

        if (registry.containsKey(licensePlate)) {
            return false;
        }
        registry.put(licensePlate, owner);
        return true;

    }

    // get method, returns value associated with a key
    public String get(LicensePlate licensePlate) {
        return registry.get(licensePlate); // Returns null if not found
    }

    // remove
    public boolean remove(LicensePlate licensePlate) {
        // Attempt to remove the entry associated with the license plate
        if (registry.remove(licensePlate) != null) {
            return true; // Successfully removed
        }
        return false; // License plate not found
    }

    // keySet()
    public void printLicensePlates() {

        if (!registry.isEmpty()) {
            for (LicensePlate plate : registry.keySet()) {
                System.out.println(plate);
            }
        } else {
            System.out.println("No license plates in the registry.");
        }
    }

    // owner of the car
    public void printOwners() {
        List<String> printedOwners = new ArrayList<>();

        for (String owner : registry.values()) {

            if (!printedOwners.contains(owner)) {
                System.out.println(owner);
                printedOwners.add(owner);
            }
        }

    }

    // if using hashset - for performance onsideration
    //Using a HashSet is beneficial because it automatically handles the uniqueness of elements. 
    //When you add elements to a HashSet, it ensures that no duplicates are stored. 
    //This is particularly useful when you want to collect unique items from a collection without manually checking for duplicates. 

    /* 
    public void printOwners() {
        Set<String> uniqueOwners = new HashSet<>(registry.values());

        if (!uniqueOwners.isEmpty()) {
            for (String owner : uniqueOwners) {
                System.out.println(owner);
            }
        } else {
            System.out.println("No owners in the registry.");
        }
    }
        */
}
