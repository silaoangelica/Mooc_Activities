package Booklist;

import java.util.ArrayList;

public class Booklist {

    // private String bookName;
    private ArrayList<String> list;

    // contrusctor
    public Booklist() {
        this.list = new ArrayList<>();
    }

    // add a book on the array
    public void add(String title) {
        list.add(title);
    }

    //remove a book.
    public void remove (int number){ 
       if(number > 0 && number <= list.size()){
        //Removes the book at the specified index. Since list indices are 0-based, 
        //subtracting 1 aligns the task number with the correct index.
         list.remove(number -1);
       } else{
        System.out.println("invalid task number");
       }
    }

    // list all the books
    public void list() {

        if (list.isEmpty()) {
            System.out.println("No books added. Please add books.");
        }

        for (int i = 0; i < list.size(); i++) {
            //list all the book number
            int bookNumber = i + 1;
            System.out.println(bookNumber + ": " + list.get(i));
        }
    }

}
