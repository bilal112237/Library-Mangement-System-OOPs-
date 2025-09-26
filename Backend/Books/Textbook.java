package Backend.Books;

public class Textbook extends Book{
    private String subject;

    public Textbook(String id, String title, String author, int copies, String subject){
        this.setId(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setCopies(copies);
        this.subject =  subject;
    }

    @Override
    public void showDetails(){
        System.out.println("Textbook's Subject: " + subject);
        System.out.println("Book Id: " + getId() +"\tTitle: " + getTitle());
        System.out.println("Author: " + getAuthor() +"\tCopies: " + getCopies());
    }
}
