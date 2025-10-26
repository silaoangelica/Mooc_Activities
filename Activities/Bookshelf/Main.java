package Bookshelf;

public class Main {
    public static void main(String[] args) {
        LibraryHold library = new LibraryHold(1000);

        Bookshelf shelf1 = new Bookshelf(500);
        Bookshelf shelf2 = new Bookshelf(500);

        library.addShelf(shelf1);
        library.addShelf(shelf2);

        Book book1 = new Book("Book A", 150);
        Book book2 = new Book("Book B", 200);
        Book book3 = new Book("Book C", 250);

        library.addBookToShelf(book1, 0);
        library.addBookToShelf(book2, 0);
        library.addBookToShelf(book3, 1);

        System.out.println("Total weight of all books in the library: " + library.shelfTotalWeight() + " kg");
    }
}
