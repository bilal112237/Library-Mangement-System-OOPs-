package Backend;

import Backend.Books.Book;

import java.util.ArrayList;

public class User {

    private String id;
    private String name;
    ArrayList <Book> borrowedBooks =  new ArrayList<>();

    public User(){

    }

    public User(String id, String name){
        this.id = id;
        this.name = name;
    }

    public User(String id, String name, ArrayList<Book> borrowedBooks){
        this.id = id;
        this.name = name;
        this.borrowedBooks = borrowedBooks;
    }

    public void showDetails(){
        System.out.println("User ID: " + id + "\tUser Name: " + name );
        System.out.println("Book Details:\t");
        if (borrowedBooks != null)
            for (int i =0;i<borrowedBooks.size();i++) {
                System.out.println("\tBook ID:" + borrowedBooks.get(i).getId());
                System.out.printf("\tBook Title: %20s |Author: %10s\n" ,borrowedBooks.get(i).getTitle(), borrowedBooks.get(i).getAuthor());
                System.out.printf("\tBorrowed Copies: %5d\n", borrowedBooks.get(i).getbCopies());
                System.out.println("--------------------------------------------------------------");
            }
        System.out.println("\n");
    }

    public void borrowBooks(Book book){
        borrowedBooks.add(book);
    }

    public void returnBooks(Book book){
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
