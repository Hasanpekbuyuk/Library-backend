package models;

public class StudyBooks extends Book{


    public StudyBooks(long bookID, String name, Author author, double price) {
        super(bookID, name, author, price);
    }

    @Override
    public String getBookType() {
        return "Study Book";
    }
}
