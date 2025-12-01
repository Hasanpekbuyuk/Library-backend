package models;

public class Journals extends Book{


    public Journals(long bookID, String name, Author author, double price) {
        super(bookID, name, author, price);
    }

    @Override
    public String getBookType() {
        return "Journal";
    }

}
