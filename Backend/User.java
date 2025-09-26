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

    public void setId(String id){
        this.id = id;
    }

    User(Book book){
        borrowedBooks.add(book);
    }

    public void setName(String name) {
        this.name = name;
    }
}
