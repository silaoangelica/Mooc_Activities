package IdenticalTwins;

public class SimpleDate {

    private int day;
    private int month;
    private int year;

    public SimpleDate(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    //getter
    public int getDay(){
        return this.day;
    }

    public int getMonth(){
        return this.month;
    }

    public int getYear(){
        return this.year;
    }

   
  //to string
    @Override
    public String toString(){
        return this.day + "." + this.month + "." + this.year;
    }

    //create new instance of comparison
    public boolean equals(Object compared){
        
        //checker: are they pointing to the same object?
        if(this == compared){
            return true;
        }
        //checker = are they the same type of object? if not, false
        if(!(compared instanceof SimpleDate)){
            return false;
        }

        //then we do the comparison here, first we need to fetch SimpleDate
        SimpleDate comparedTo = (SimpleDate) compared;

      // Compare all fields
        return this.day == comparedTo.day &&
           this.month == comparedTo.month &&
           this.year == comparedTo.year;

    }
   
}
