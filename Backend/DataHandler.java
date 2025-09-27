package Backend;

import Backend.Books.Book;

import java.io.*;
import java.util.ArrayList;

public class DataHandler {

    static Library library = new Library();

    static String f1="Users.csv";
    static String f2="Transactions.csv";
    static String f3="Books.csv";

    File fUsers = new File(f1);
    File fTransactions = new File(f2);
    File fBooks = new File(f3);

    static BufferedWriter bw1;
    static BufferedReader br1;

    static {
        try {
            bw1 = new BufferedWriter(new FileWriter(f1,true));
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

    static BufferedWriter bW3;
    static BufferedReader br3;


    static {
        try {
            bW3 = new BufferedWriter(new FileWriter(f3,true));
            br3 = new BufferedReader(new FileReader(f3));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public DataHandler() throws IOException {
        System.out.println("Can't Save Data Something went wrong!");
    }

    public static void readFile(int ch){
        if (ch == 1) {
            try {
                String line;
                while((line= br1.readLine()) != null){
                    String [] values = line.split(",");
                    if (values.length >= 6){
                        String id = values[0].trim();
                        String name = values[1];

                        ArrayList<Book> borrowedBooks = parseBorrowedBooks(values);
                        User user = new User(id,name, borrowedBooks);
                        library.users.add(user);
                    }
                }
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
            try {
                bW3.write("\n");
                bW3.close();
            } catch (Exception e) {
                System.out.println("Unexpected Error!");
            }
        }
    }

    private static ArrayList<Book> parseBorrowedBooks(String[]  values){
        ArrayList<Book> books= new ArrayList<>();
        String bookData;

        for (int i = 2;i<values.length;i++){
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
            int copies  = Integer.parseInt(bookValues[3]);

            book = new Book(id, title, author,copies);
            return book;
        }
        return null;
    }


//    public static void addRecord(int ch,String str){
//        if (ch == 1) {
//            try {
//                bW1.write(str + "\n");
//                bW1.close();
//            } catch (Exception e) {
//                System.out.println("Unexpected Error!");
//            }
//        }
//        if (ch == 2) {
//            try {
//                bW2.write(str + "\n");
//                bW2.close();
//            } catch (Exception e) {
//                System.out.println("Unexpected Error!");
//            }
//        }
//        if (ch == 3) {
//            try {
//                bW3.write(str + "\n");
//                bW3.close();
//            } catch (Exception e) {
//                System.out.println("Unexpected Error!");
//            }
//        }
//    }
}


