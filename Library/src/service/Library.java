package service;

import models.Book;
import models.Reader;
import repo.BookRepository;
import repo.ReaderRepository;

import java.util.*;

public class Library {

    private BookRepository books;

    private ReaderRepository readers;

    private List<String> invoices = new ArrayList<>();

    private Set<Long> borrowedBookId = new HashSet<>();

    public Library(BookRepository books, ReaderRepository readers){
        this.books = books;
        this.readers = readers;

    }

    public List<Book> getBooks(){
        return books.findAll();
    }

    public Reader getReader(long readerId){
        return readers.findById(readerId);
    }

    public void newBook(Book b){
        books.save(b);
    }

    public void showBook(Book b){
        if (b == null){
            System.out.println("Book not found.");
        }
        else {
            System.out.println(b.display());
        }
    }

    public Book selectedById(long id){
        return books.findById(id);
    }

    public List<Book> selectByName(String name){
        return books.findByName(name);
    }

    public List<Book> selectByAuthor(String authorName){
        return books.findByAuthorName(authorName);
    }

    public boolean updateBook(long id, String newName, String newEdition, Double newPrice){
        Book b = books.findById(id);
        if (b == null){
            return false;
        }
        if (newName != null){
            b.setName(newName);
        }
        if (newEdition != null){
            b.setEdition(newEdition);
        }
        if (newPrice != null){
            b.setPrice(newPrice);
        }
        return true;
    }

    public boolean deleteBook(long id){
        if (borrowedBookId.contains(id)){
            return false;
        }
        return books.deleteById(id);
    }

    public List<Book> listByCategory(Class<?> bookClass){
        List<Book> all = books.findAll();
        List<Book> result = new ArrayList<>();

        for (Book b : all){
            if (bookClass.isInstance(b)){
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> listByAuthor(String authorName){
        return books.findByAuthorName(authorName);
    }

    public boolean lendBook(long readerId, long bookId){
        Reader r = readers.findById(readerId);
        Book b = books.findById(bookId);

        if (r == null || b == null){
            return false;
        }
        if (!"AVAILABLE".equals(b.getStatus())){
            return false;
        }
        if (!r.getRecord().canBorrow()){
            return false;
        }

        b.changeOwner(r);
        b.updateStatus("Borrowed");
        borrowedBookId.add(bookId);
        r.getRecord().incBookIssued();

        double price = b.getPrice();
        String inv = String.format("ÖDÜNÇ | Okuyucu: %d | Kitap: %d | Ücret: %.2f TL", r.getId(), b.getBookID(), price);
        invoices.add(inv);
        System.out.println("Fatura kesildi: " + price + " TL");

        return true;
    }

    public boolean takeBackBook(long readerId, long bookId){
        Reader r = readers.findById(readerId);
        Book b = books.findById(bookId);

        if (r == null || b == null){
            return false;
        }
        if (!borrowedBookId.contains(bookId)){
            return false;
        }
        if (b.getOwner() == null || b.getOwner().getId() != r.getId()){
            return false;
        }

        b.changeOwner(null);
        b.updateStatus("AVAILABLE");
        borrowedBookId.remove(bookId);
        r.getRecord().decBookIssued();

        double refund = b.getPrice();
        String inv = String.format("İADE | Okuyucu: %d | Kitap: %d | İade: %.2f TL", r.getId(), b.getBookID(), refund);
        invoices.add(inv);
        System.out.println("Ücret iade edildi: " + refund + " TL");

        return true;
    }

    public List<String> getInvoices(){
        return invoices;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Library libary = (Library) object;
        return Objects.equals(books, libary.books) && Objects.equals(readers, libary.readers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(books, readers);
    }

    @Override
    public String toString() {
        return "Libary{" +
                "books=" + books +
                ", readers=" + readers +
                ", invoices=" + invoices +
                ", borrowedBookId=" + borrowedBookId +
                '}';
    }
}
