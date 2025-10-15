package Backend.Books;

import java.util.Scanner;

public class Book {
    Scanner scan = new Scanner(System.in);
    private String id;
    private String title;
    private String author;
    private int copies;
    private int bCopies;

    public Book(){

    }
    // Constructor for basic Book (without bCopies)
    public Book(String id, String title, String author, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.bCopies = 0; // default value
    }

    // Constructor for B (with bCopies)
    public Book(String id, String title, String author, int copies, int bCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.bCopies = bCopies;
    }

    public Book(int id){
        this.id = "#bk"+id;
    }

    public void setDetails(){
        // id is already set using constructor
        System.out.println("Enter Title:");
        title= scan.nextLine();
        System.out.println("Enter Author Name:");
        author= scan.nextLine();
        System.out.println("Enter Copies:");
        copies= scan.nextInt();
        }


    public void showDetails(){
        System.out.println("Book ID: " + id + "\tBook Title: " + title);
        System.out.println("Author Name: " + author + "\tBook Copies: " + copies);
    }

    //Getter and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public int getbCopies() {
        return bCopies;
    }

    public void setbCopies(int bCopies) {
        this.bCopies = bCopies;
    }
}
