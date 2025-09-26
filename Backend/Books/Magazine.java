package Backend.Books;

public class Magazine extends Book{
    private int issueNo;

    public Magazine(String id, String title, String author, int copies, int issueNo){
        this.setId(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setCopies(copies);
        this.issueNo =  issueNo;
    }

    @Override
    public void showDetails(){
        System.out.println("Book was issued: " + issueNo);
        System.out.println("Book Id: " + getId() +"\tTitle: " + getTitle());
        System.out.println("Author: " + getAuthor() +"\tCopies: " + getCopies());
    }

}
