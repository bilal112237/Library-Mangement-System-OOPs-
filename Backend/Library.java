package Backend;

import Backend.Books.Book;

import java.util.ArrayList;

public class Library {
    private int totalBooks;
    private int borrowedBooks;

    private ArrayList<Book> books = new ArrayList<>();

    public void showInventory(){
        System.out.println("Total Books: " + totalBooks);
        for (Book b: books){
            b.showDetails();
            System.out.println();
        }
    };

    public Book searchBook(String searchId){
        for (Book b: books){
            if (b.getId().equals(searchId))
                return b;
        }
        System.out.println("No book was found!");
        return null;
    }

    public void add(Book b){
        totalBooks += 1;
        books.add(b);
    }

    public void borrowBooks(String searchId, int copies){
        Book b= searchBook(searchId);
        System.out.println("You have borrowed Book successfully!/n" + b.getTitle());
        b.setCopies(b.getCopies()-copies);
        b.setbCopies(copies);
        totalBooks -= 1;
        borrowedBooks += copies;
    }

    public void returnBooks(String searchId,int copies){
        Book b= searchBook(searchId);
        System.out.println("You have returned Book successfully!/n" + b.getTitle());
        b.setCopies(b.getCopies()+copies);
        b.setbCopies(b.getbCopies()-copies);
        totalBooks += 1;
        borrowedBooks -= copies;
    }
}
