package Backend;

public class Utility {

    static Library library = new Library();
    static User u = new User();

    public static String userStr(){
        String str ="";
        int i = 0;
        while (i<library.users.size()){
            str += library.users.get(i).toString()+ ",";
        }
        return str;
    }
}
