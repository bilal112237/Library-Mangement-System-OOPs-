import Backend.*;
import Backend.Books.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    //Initializing Objects and Variables

    public static int id = 1;
    public static String searchId;
    public static int copies;

    static Scanner sc= new Scanner(System.in);
    static Library library = new Library();
    static User user = new User();
    static Transactions transaction = new Transactions();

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

    static void getSearch(String option){
        System.out.println("Enter book Id to" + option + ":");
        searchId = sc.nextLine();
        System.out.println("Enter no of copies to" + option + ":");
        copies = sc.nextInt();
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
                library.add(m); //Adding book to Library
                m.showDetails();
            }
            case 2 -> {
                b.setDetails();
                System.out.println("Genre?");
                String genre = sc.next();
                Novel n = new Novel(b.getId(), b.getTitle(), b.getAuthor(), b.getCopies(), genre);
                library.add(n); //Adding book to Library
                n.showDetails();
            }
            case 3 -> {
                b.setDetails();
                System.out.println("Subject?");
                String subject = sc.next();
                Textbook tb = new Textbook(b.getId(), b.getTitle(), b.getAuthor(), b.getCopies(), subject);
                library.add(tb); //Adding book to Library
                tb.showDetails();
            }
            case 4->{
                b.setDetails();
                library.add(b); //Adding book to Library
                b.showDetails();
            }
        }
    }

    public static void main(String[] args) {

        while (true)
        {
         printMenu();
         System.out.println("Enter Your Choice:");
            int ch = sc.nextInt();
            sc.nextLine(); //Clearing out the buffer from last String input

        switch(ch){
            case 1:
                addLogic();//Adding a Book
                break;
            case 2:
                getSearch("Borrow");
                library.borrowBooks(searchId,copies);
                break;
            case 3:
                getSearch("Return");
                library.returnBooks(searchId,copies);
                break;
            case 4:
                library.showInventory();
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
            case 6:
                //Display All Users History

            case 7:
                //Display Transaction History

            case 8:
                System.exit(0);
        }
        }
    }
}
