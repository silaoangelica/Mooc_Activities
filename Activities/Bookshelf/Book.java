package Bookshelf;

public class Book {
    
    private String name;
    private int weight;

    public Book(String name, int weight){
        this.name = name;
        this.weight = weight;
    }

    //getter, you need to access name and weight on the main java file
    public String getName(){
        return this.name;
    }

    public int getWeight(){
        return this.weight;
    }

    //pass the data to main.java
    public String toString(){
        return this.name + " | " + this.weight + " kg";
    }
}
