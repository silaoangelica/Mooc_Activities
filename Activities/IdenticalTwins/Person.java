package IdenticalTwins;

public class Person {

    private String name;
    private SimpleDate date;

    public Person(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

     public Person(String name, SimpleDate date) {
        this.name = name;
        this.date = date;
    }
    
   @Override
    public String toString(){
        return "Name: " + this.name + ", Birthday: " + this.date;
    }

    @Override
    public boolean equals(Object compared){
        //same object?
        if(this == compared){
            return true;
        }

        //wrong type?
        if(!(compared instanceof Person)){
            return false;
        }

        //safe cast
        Person comparedTo = (Person) compared;

        //compare name + date
        return this.name.equals(comparedTo.name) && this.date.equals(comparedTo.date);
    }

    
}
