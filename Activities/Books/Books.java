package Books;

public class Books {
    
    private String name;
    private int year;

    //constructor
    public Books(String name, int year){
        this.name = name;
        this.year = year;
    }

    //getter
    public String getName(){
        return this.name;
    }

    public int getYear(){
        return this.year;
    }

    public String toString(){
        return "Book name: " + this.name + "| Year: " + this.year;
    }
}
