package Backend;

import java.util.ArrayList;

public class Transactions {

    private ArrayList<Transactions> transaction = new ArrayList<>();

    private User user = new User();
    protected String dateBrw;
    protected String dueDate;

    public Transactions(){

    }

    public Transactions (User user, String dateBrw,String dueDate){
        this.user = user;
        this.dateBrw = dateBrw;
        this.dueDate = dueDate;
    }
    public void showDetails(){
        user.showDetails();
        System.out.println("Date Borrowed: " + dateBrw);
        System.out.println("Due Date: \t" + dueDate);
    }

    public void saveTransaction(Transactions t){
        transaction.add(t);
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
