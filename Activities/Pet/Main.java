package Pet;

public class Main {

   public static void main(String[] args) {
     Pet pet1 = new Pet("cookie");
    Person person1 = new Person("angelica", pet1);
    
    System.out.println(person1);
   }
}
