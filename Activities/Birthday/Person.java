package Birthday;

public class Person {

    private String name;
    private int age;
    private SimpleDate birthday;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    //getter
    public String name(){
        return this.name;
    }

    public int age(){
        return this.age;
    }

    public Person(String name, SimpleDate date){
        this.name = name;
        this.birthday = date;
    }

    public Person(String name, int day, int month, int year){
        this.name = name;
        this.birthday = new SimpleDate(day, month, year);
    }

    @Override
    public String toString() {
    return this.name + ", born on " + this.birthday;
}
    
}
