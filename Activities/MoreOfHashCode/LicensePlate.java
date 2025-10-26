package MoreOfHashCode;

import java.util.Objects;

public class LicensePlate {

     // don't modify existing parts of this class

    // these instance variables have been defined as final, meaning 
    // that once set, their value can't be changed
    private final String liNumber;
    private final String country;

    public LicensePlate(String country, String liNumber) {
        this.liNumber = liNumber;
        this.country = country;
    }

    //implement the equals method;
    public boolean equals(Object obj){
        //check if same reference
        if(this == obj){
            return true;
        }

        //check if same class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        //cast
         LicensePlate other = (LicensePlate) obj;

      // Compare the relevant fields
        return Objects.equals(liNumber, other.liNumber) &&
               Objects.equals(country, other.country);
    }

    //implement the hascode
    @Override
    public int hashCode() {
        return Objects.hash(liNumber, country);
    }


    @Override
    public String toString() {
        return country + " " + liNumber;
    }
}
