package Backend;

import Backend.Books.Book;

import java.io.*;
import java.util.ArrayList;

public class DataHandler {

    public static Library library = new Library();

    static String f1="Users.csv";
    static String f2="Transactions.csv";
    static String f3="Books.csv";

    static BufferedReader br1;

    static {
        try {
            br1 = new BufferedReader(new FileReader(f1));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static BufferedWriter bW2;
    static BufferedReader br2;


    static {
        try {
            bW2 = new BufferedWriter(new FileWriter(f2,true));
            br2 = new BufferedReader(new FileReader(f2));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static BufferedReader br3;


    static {
        try {
            br3 = new BufferedReader(new FileReader(f3));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public DataHandler() throws IOException {
        System.out.println("Can't Save Data Something went wrong!");
    }
                                                                /*Reading Begins*/
    public static void readUsersFile() {
        try {
            String line;
            while((line = br1.readLine()) != null){
                String[] values = line.split(",");
                if (values.length >= 2){
                    String id = values[0].trim();
                    String name = values[1];
                        ArrayList<Book> borrowedBooks = parseBorrowedBooks(values, 'u');
                        User user = new User(id, name, borrowedBooks);
                        library.users.add(user);

                    //For testing Only
//                    library.showUsers();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unexpected Error!");
        }
    }

    public static void readTransactionsFile() {
        try {
            String line;
            while((line = br2.readLine()) != null){
                String[] values = line.split(",");
                if (values.length >= 4){
                    String brwDate = values[0].trim();
                    String dueDate = values[1].trim();
                    String id = values[2].trim();
                    String name = values[3].trim();

                    ArrayList<Book> books = parseBorrowedBooks(values,'t'); //User's multiple books

                    User user = new User(id, name, books);
                    Transactions transactions = new Transactions(user,brwDate,dueDate);

                    library.transactions.add(transactions); // Loading Users to Memory
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unexpected Error!");
        }
    }

    public static void readBooksFile() {
        try {
            String line;
            while((line = br3.readLine()) != null){
                String[] values = line.split(",");

                String id = values[0].trim();
                String title = values[1];
                String author = values[2];
                int copies = Integer.parseInt(values[3]);
                int bCopies = Integer.parseInt(values[4]);

                Book book = new Book(id, title, author, copies, bCopies);
                library.books.add(book); // Loading Book to Memory
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unexpected Error!");
        }
    }

    private static ArrayList<Book> parseBorrowedBooks(String[]  values,char user_tran) {
        ArrayList<Book> books = new ArrayList<>();
        String bookData;
        int i = 2;

        if (user_tran == 't') {
            i = 4; // If transaction method calls read from 4th index(Books start from their)
        }
        for (; i < values.length; i++) {
            bookData = values[i].trim();
            books.add(parseBook(bookData));
        }

        return books;
    }

    private static Book parseBook(String data){
        Book book;
        String [] bookValues = data.split(":");
        if (!(bookValues[0].isEmpty())){
            String id = bookValues[0].trim();
            String title  = bookValues[1].trim();
            String author  = bookValues[2].trim();
            int copies  = Integer.parseInt(bookValues[3].trim());

            book = new Book(id, title, author,copies);
            return book;
        }
        return null;
    }

                                                                            /*Writing Files Begins*/

    public static void addRecord(int ch){
        if (ch == 1) {
            try(BufferedWriter bw1 = new BufferedWriter(new FileWriter(f1))) {
                //Reading Users Arraylist Then Writing To File

                String line;
                for (User u: library.users){
                    line = u.getId();
                    line += "," + u.getName() + ",";
                    if (!(u.borrowedBooks.isEmpty()))
                        for (Book b : u.borrowedBooks) {
                            line +=  b.getId();
                            line += ":" + b.getTitle();
                            line += ":" + b.getAuthor();
                            line += ":" + b.getbCopies() + ",";
                        }
                    bw1.write(line + ",\n");
                }
                bw1.write("\n");
            } catch (Exception e) {
                System.out.println("Unexpected Error!");
            }
        }
        if (ch == 2) {
            try {
                bW2.write("\n");
                bW2.close();
            } catch (Exception e) {
                System.out.println("Unexpected Error!");
            }
        }
        if (ch == 3) {
            try (BufferedWriter bW3 = new BufferedWriter(new FileWriter(f3))){
                String line;
                for (Book b :library.books){
                    line = b.getId();
                    line += "," + b.getTitle();
                    line += "," + b.getAuthor();
                    line += "," + b.getCopies();
                    line += "," + b.getbCopies();
                    bW3.write(line + "\n");
                }
            } catch (Exception e) {
                System.out.println("Unexpected Error!");
            }
        }
    }
}


