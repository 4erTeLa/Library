package essence;

public class Book {
    int id;
    String title;
    String author;
    int year;
    String isbn;
    public boolean available = true;

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getIsbn() {
        return isbn;
    }

    public void allGetter(){
        getId();
        getTitle();
        getAuthor();
        getYear();
        getIsbn();
        isAvailable();
    }


    public boolean isAvailable(){
        return available;
    }

    public void takeBook (){
        available = false;
    }

    public void returnBook (){available = true;}

    public Book(int id, String title, String author, int year, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "Книга  " + title + "\n" +
                "id=" + id + "\n" +
                "название=" + title + "\n" +
                "автор=" + author + "\n" +
                "год выпуска=" + year +"\n" +
                "isbn=" + isbn +  "\n" +
                "в наличии=" + available;
    }
}
