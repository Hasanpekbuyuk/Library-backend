package repo;

import models.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookRepository {

    private final Map<Long, Book> storage = new HashMap<>();

    public void save(Book b){
        storage.put(b.getBookID(), b);
    }

    public Book findById(long id){
        return storage.get(id);
    }

    public List<Book> findAll(){
        return new ArrayList<>(storage.values());
    }

    public boolean deleteById(long id){
        return storage.remove(id) != null;
    }

    public List<Book> findByName(String name){
        List<Book> result = new ArrayList<>();
        for (Book b : storage.values()){
            if (b.getName().equalsIgnoreCase(name)){
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> findByAuthorName(String authorName){
        List<Book> result = new ArrayList<>();
        for (Book b : storage.values()){
            if (b.getAuthor() != null && b.getAuthor().getName().equalsIgnoreCase(authorName)){
                result.add(b);
            }
        }
        return result;
    }
}
