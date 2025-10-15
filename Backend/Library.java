package Backend;

import Backend.Books.Book;

import java.util.ArrayList;

public class Library {
    private int totalBooks;
    private int borrowedBooks;

    protected ArrayList<Book> books = new ArrayList<>();
    protected ArrayList<User> users = new ArrayList<>();
    protected ArrayList<Transactions> transactions = new ArrayList<>();

    public void showInventory(){
        System.out.println("Total Books: " + totalBooks);
        for (Book b: books){
            b.showDetails();
            System.out.println();
        }
    }

    public void showUsers(){
        if (users.isEmpty())
            System.out.println("Found No users");
        for (User u: users){
            u.showDetails();
        }
            System.out.println("Last User");
    }

    public void showTransactions(){
        for (Transactions t: transactions){
            t.showDetails();
            System.out.println();
        }
        if (transactions == null)
            System.out.println("No transactions found");

    }

    public Book searchBook(String searchId){
        for (Book b: books){
            if (b.getId().equals(searchId))
                return b;
        }
        System.out.println("No book was found!");
        return null;
    }

    public void addBook(Book b){
        totalBooks += b.getCopies();
        books.add(b);
        System.out.println("Book Has Been Added Successfully!");
    }

    //User Registration
    public void regUser(User u){
        users.add(u);
    }

    //Transactions ADD
    public void addTransaction(Transactions t){
        transactions.add(t);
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
