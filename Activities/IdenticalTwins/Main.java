package IdenticalTwins;

public class Main {
    
    public static void main(String[] args) {
        
        //true
        SimpleDate bday1 = new SimpleDate(29, 01, 1999);
        Person person1 = new Person("Angelica", bday1);

        SimpleDate bday2 = new SimpleDate(29, 01, 1999);
        Person person2 = new Person("Angelica", bday2);


        //not true
        SimpleDate bday3 = new SimpleDate(29, 02, 1999);
        Person person3 = new Person("Meryll", bday3);


        System.out.println(person1.equals(person2)); //TRUE
        System.out.println(person1.equals(person3)); //FALSE
    }
}
