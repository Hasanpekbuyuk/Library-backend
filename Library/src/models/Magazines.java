package models;

public class Magazines extends Book{


    public Magazines(long bookID, String name, Author author, double price) {
        super(bookID, name, author, price);
    }

    @Override
    public String getBookType() {
        return "Magazine";
    }
}
