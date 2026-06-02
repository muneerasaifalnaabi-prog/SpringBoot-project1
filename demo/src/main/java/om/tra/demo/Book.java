package om.tra.demo;

public class Book {
    String author ;
    String id ;
    String name ;

    public Book(String author, String id, String name) {
        this.author = author;
        this.id = id;
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
