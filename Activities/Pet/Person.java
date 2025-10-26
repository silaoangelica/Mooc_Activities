package Pet;

public class Person {
    
    private String name;
    private Pet pet;

    public Person(String name){
        this.name = name;
    }
    
    public String getName(){
        return this.name;
    }

    public Person(String name, Pet pet){
        this.name = name;
        this.pet = pet;
    }

    @Override
    public String toString(){
        return this.name + " has a pet " + pet.petName();
    }
}
