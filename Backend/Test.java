package Backend;

import java.io.IOException;

public class Test {
    public static void main(String[] args){

        Library lib = new Library();
        lib = DataHandler.library;

        //Reading Files
        DataHandler.readUsersFile();
        lib.showUsers();
//        DataHandler.readTransactionsFile();
//        lib.showTransactions();
//        DataHandler.readBooksFile();
//        lib.showInventory();

        //Writing Files
        DataHandler.addRecord(1);
        System.out.println("Users saved!");

//        str = Utility.userStr();
//        DataHandler.addRecord(2);
//        System.out.println("Transactions saved!");
//
//        DataHandler.addRecord(3);
//        System.out.println("Books saved!");

    }
}
