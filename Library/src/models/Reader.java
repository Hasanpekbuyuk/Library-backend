package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reader extends Person{
    private long id;

    private MemberRecord record;



    public Reader(long id, String name, MemberRecord record) {
        super(name);
        this.id = id;
        this.record = record;
    }

    public long getId(){
        return id;
    }

    public MemberRecord getRecord() {
        return record;
    }

    @Override
    public String whoyouare() {
        return "Reader";
    }

    public void purchaseBook(Book book){
        System.out.println(getName() + "purchased: " + book.getTitle());
    }

    public void borrowBook(Book book){
        System.out.println(getName() + "borrow (request): " + book.getTitle());
    }

    public void showBook(Book book){
        System.out.println(book.display());
    }
}
