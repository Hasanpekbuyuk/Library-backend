package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Author extends Person{

    private long id;


    public Author(long id, String name) {
        super(name);
        this.id = id;
    }

    public long getId(){
        return id;
    }

    @Override
    public String whoyouare() {
        return "Author";

    }

    public void newBook(Book book){
        System.out.println("Author::new_book called for " + book.getTitle());
    }

    public void showBook(Book book){
        System.out.println(book.display());
    }

}
