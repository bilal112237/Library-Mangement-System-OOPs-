package Backend.Books;

public class Novel extends Book{
    private String genre;

    public Novel(String id, String title, String author, int copies, String genre){
        this.setId(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setCopies(copies);
        this.genre =  genre;
    }

    @Override
    public void showDetails(){
        System.out.println("Novel's Genre: " + genre);
        System.out.println("Book Id: " + getId() +"\tTitle: " + getTitle());
        System.out.println("Author: " + getAuthor() +"\tCopies: " + getCopies());
    }

}
