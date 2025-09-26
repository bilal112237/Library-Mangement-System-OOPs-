package Backend;

import java.util.ArrayList;

public class Transactions {

    private ArrayList<Transactions> transaction = new ArrayList<>();

    private String user;
    protected String book;
    protected int quantity;
    protected String dateBrw;
    protected String dueDate;

    public Transactions(){}

   public Transactions(String user, String book, int quantity, String dateBrw, String dueDate){
       this.user = user;
       this.book = book;
       this.quantity = quantity;
       this.dateBrw = dateBrw;
       this.dueDate = dueDate;
   }

    public void saveTransaction(Transactions t){
        transaction.add(t);
    }
}
