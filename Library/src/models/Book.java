package models;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Book {

    private long bookID;

    private Author author;

    private String name;

    private double price;

    private String status = "AVAILABLE";

    private String edition;

    private LocalDate dateOfPurchase = LocalDate.now();

    private Reader owner;

    public Book(long bookID, String name, Author author, double price){

        this.bookID = bookID;
        this.name = name;
        this.author = author;
        this.price = price;
        this.edition = "1.";

    }

    public abstract String getBookType();

    public String getTitle(){
        return name;
    }

    public Author getAuthor(){
        return author;
    }

    public void changeOwner(Reader reader){
        this.owner = reader;
    }

    public Reader getOwner(){
        return owner;
    }

    public void updateStatus(String newStatus){
        this.status = newStatus;
    }

    public String display(){
        String ownerName = owner == null ? "-" : owner.getName();
        return "#%d | %s | %s | %s | owner: %s".formatted(bookID, name, author != null ? author.getName() : "-", status,ownerName );
    }

    public long getBookID(){
        return bookID;
    }

    public void setBookID(long bookID){
        this.bookID = bookID;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Book book = (Book) object;
        return bookID == book.bookID;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(bookID);
    }

    @Override
    public String toString() {
        return "Book{" +
                "author=" + author +
                ", bookID=" + bookID +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", status='" + status + '\'' +
                ", edition='" + edition + '\'' +
                ", dateOfPurchase=" + dateOfPurchase +
                ", owner=" + owner +
                '}';
    }
}
