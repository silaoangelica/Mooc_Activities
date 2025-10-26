package Bookshelf;

import java.util.ArrayList;

public class Bookshelf {

    private int maxWeight;
    private ArrayList<Book> books;

    // constructor
    public Bookshelf(int maxWeight) {
        this.maxWeight = maxWeight;
        this.books = new ArrayList<>();
    }

    // getter
    public int getMaxWeight() {
        return this.maxWeight;
    }

    // LOGIC: if bookshelf is full, no one can add a book
    // compute the weight constraint of all books
    public void addItem(Book book) {

        // conclude the original total weight is 0
        int totalWeight = 0;

        // then loop through the existing books
        for (Book b : books) {
            // get the total book weight
            totalWeight = totalWeight + b.getWeight();
        }

        // then add another book, checking will occur here
        if (totalWeight + book.getWeight() <= maxWeight) {
            books.add(book);
            System.out.println("Added: " + book.getName() + " | Weight: " + book.getWeight());
        } else {
            System.out.println(
            "Cannot add: " + book.getName() + " | Weight: " + book.getWeight() + " exceeds max capacity.");
        }
    }

    //you need to create a total of all the books here so u can use the method in the library
    public int getShelfTotalWeight(){

        int totalWeight = 0;

        for(Book b : books){
            totalWeight = totalWeight + b.getWeight();
        }
        return totalWeight;
    }

    public String toString() {

        // checker, show this if book array is empty;
        if (books.isEmpty()) {
            return "No books to show";
        }

        // show all books
        StringBuilder sb = new StringBuilder();
        for (Book b : books) {
            sb.append(b.getName()).append(" (").append(b.getWeight()).append(" kg)\n");
        }
        return sb.toString().trim(); // remove the last newline if needed
    }
}
