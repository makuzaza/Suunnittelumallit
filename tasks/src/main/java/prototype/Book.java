package prototype;

public class Book implements Prototype {
    private String title;
    private String author;
    private String genre;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    @Override
    public Book clone() {
        return new Book (this.title, this.author, this.genre);
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " [" + genre + "]";
    }
}
