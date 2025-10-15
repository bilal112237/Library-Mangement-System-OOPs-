import Backend.*;
import Backend.Books.*;
import java.time.*;

import java.util.Scanner;

public class Main {

    //Initializing Objects and Variables

    public static int id = 1;
    public static String searchId;
    public static int copies;
    static LocalDate currentDate;
    static LocalDate dueDate;

    static Scanner sc= new Scanner(System.in);

    public static Library lib = new Library();

    static Library library = new Library();
    static User user = new User();
    static Transactions transaction = new Transactions();

    static Transactions addTransaction(User user){
        transaction.setUser(user);
        setDates();
        return transaction;
    }

    public static void main(String[] args) {
//        test();

        //Connecting lib (Object Reference) of DataHandler From Library CLass
        lib = DataHandler.library;


        //Reading Files
        DataHandler.readUsersFile();
        DataHandler.readTransactionsFile();
        DataHandler.readBooksFile();
        System.out.println("Files Are Read!");


        while (true)
        {
            printMenu();
            System.out.println("Enter Your Choice:");
            int ch = sc.nextInt();
            sc.nextLine(); //Clearing out the buffer from last String input

            Book book = new Book();

            switch(ch){
                case 1:
                    addLogic();//Adding a Book
                    break;
                case 2:
                    book = getDetails("Borrow");
                    user.borrowBooks(book); //Borrowed Book
                    library.borrowBooks(searchId,copies);
                    //AddTransactions
                    transaction = addTransaction(user);
                    library.addTransaction(transaction);
                    break;
                case 3:
                    book = getDetails("Return");
                    user.returnBooks(book);
                    library.returnBooks(searchId,copies);
                    //AddTransactions
                    transaction = addTransaction(user); //Adding User(In array list) To Transactions
                    library.addTransaction(transaction);
                    break;
                case 4:
                    lib.showInventory();
                    break;
                case 5:
                    //Register User
                    int id = 0;
                    String name = null;
                    try{
                        System.out.println("Enter User ID:");
                        id= sc.nextInt();
                        if (id<=0)
                            throw new Exception();
                        System.out.println("Enter User Name:");
                        name = sc.nextLine();
                    }
                    catch (Exception e){
                        e.getMessage();
                    }
                    user.setId("Lib_user#"+id);
                    user.setName(name);
                    library.regUser(user);
                    break;
                case 6:
                    //Display All Users History
                    lib.showUsers();
                    break;
                case 7:
                    //Display Transaction History
                    lib.showTransactions();
                    break;
                case 8:
                    String str = Utility.userStr();
                    DataHandler.addRecord(1);
                    System.out.println("Users saved!");

                    str = Utility.userStr();
                    DataHandler.addRecord(2);
                    System.out.println("Transactions saved!");

                    str = Utility.userStr();
                    DataHandler.addRecord(3);
                    System.out.println("Books saved!");

                    System.exit(0);
                    break;
            }
        }
    }

    static void printMenu(){
        System.out.println("""
╔═══════════════════════════════════╗
║          📚 LIBRARY MENU          ║
╠═══════════════════════════════════╣
║  1.  Add Book                     ║
║  2.  Borrow Book                  ║
║  3.  Return Book                  ║
║  4.  Show All Books               ║
║  5.  Register User                ║
║  6.  Show All Users               ║
║  7.  Show Transaction History     ║
║  8.  Exit Library                 ║
╚═══════════════════════════════════╝
                """);
    }

    static Book getDetails(String option){
        System.out.println("Enter book Id to" + option + ":");
        searchId = sc.nextLine();

        Book brwBook = new Book();
        brwBook = library.searchBook(searchId);

        System.out.println("Enter no of copies to" + option + ":");
        copies = sc.nextInt();
        return brwBook;
    }

    static void addLogic(){
        Book b = new Book(id);      id += 1;

        System.out.println("""
                1.Magazine
                2.Novel
                3.Textbook
                4.Other
                """);
        System.out.println("Enter a choice:");
        int ch = sc.nextInt();
        sc.nextLine();

        switch(ch) {
            case 1 -> {
                b.setDetails();
                System.out.println("Issue Number?");
                int issueNo = sc.nextInt();
                Magazine m = new Magazine(b.getId(), b.getTitle(), b.getAuthor(), b.getCopies(), issueNo);
                library.addBook(m); //Adding book to Library
                m.showDetails();
            }
            case 2 -> {
                b.setDetails();
                System.out.println("Genre?");
                String genre = sc.next();
                Novel n = new Novel(b.getId(), b.getTitle(), b.getAuthor(), b.getCopies(), genre);
                library.addBook(n); //Adding book to Library
                n.showDetails();
            }
            case 3 -> {
                b.setDetails();
                System.out.println("Subject?");
                String subject = sc.next();
                Textbook tb = new Textbook(b.getId(), b.getTitle(), b.getAuthor(), b.getCopies(), subject);
                library.addBook(tb); //Adding book to Library
                tb.showDetails();
            }
            case 4->{
                b.setDetails();
                library.addBook(b); //Adding book to Library
                b.showDetails();
            }
        }
    }

    public static void setDates(){
        currentDate = LocalDate.now();
        System.out.println("Today's Date is: " + currentDate);
        dueDate = currentDate.plusWeeks(2);
        System.out.println("The due date is: " + dueDate);
    }
}
