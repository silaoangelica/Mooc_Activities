package Bookshelf;

import java.util.ArrayList;

public class LibraryHold {

    private int maximumLibWeight;
    private ArrayList<Bookshelf> library;

    public LibraryHold(int maximumLibWeight){
        this.maximumLibWeight = maximumLibWeight;
        this.library = new ArrayList<>();
    }

    public int getMaximumLibWeight(){
        return this.maximumLibWeight;
    }
     public void addShelf(Bookshelf shelf) {
        library.add(shelf);
    }

    //get the total weight of shelf
    public int shelfTotalWeight(){

        int totalWeight = 0;

        for(Bookshelf shelf : library){
             totalWeight = totalWeight + shelf.getShelfTotalWeight();
        }
        return totalWeight;
    }

       public void addBookToShelf(Book book, int shelfIndex) {
        if (shelfIndex >= 0 && shelfIndex < library.size()) {
            Bookshelf shelf = library.get(shelfIndex);
            shelf.addItem(book);
        } else {
            System.out.println("Invalid shelf index.");
        }
    }
}
