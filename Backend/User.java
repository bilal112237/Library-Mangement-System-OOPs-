package Backend;

import Backend.Books.Book;

import java.util.ArrayList;
import java.util.List;

public class User {

    private String id;
    private String name;
    private ArrayList <Book> borrowedBooks =  new ArrayList<>();

    public User(){

    }

    public User(String id, String name, ArrayList<Book> borrowedBooks){
        this.id = id;
        this.name = name;
        this.borrowedBooks = borrowedBooks;
    }

    public void showDetails(){
        System.out.println("Book ID: " + id + "User Name: " + name );
        System.out.println("\tBorrowed Book Copies: " + borrowedBooks.getFirst().getCopies());
    }

    public void addBrw(Book book){
        borrowedBooks.add(book);
    }

    public void returnBrw(Book book){
        borrowedBooks.remove(book);
    }

    public void setId(String id){
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }
}
