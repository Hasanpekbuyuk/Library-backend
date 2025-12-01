package models;

public class Librarian extends Person {

    private String password;

    public Librarian(String name, String password) {
        super(name);
        this.password = password;
    }

    @Override
    public String whoyouare() {
        return "Librarian";
    }

    public void searchBook(String query){
        System.out.println("Searching: " + query);
    }

    public void verifyMember(MemberRecord rec){
        System.out.println("Verified member: " + rec.getMemberId());
    }

    public void issueBook(Book b){
        System.out.println("Issuing: " + b.getTitle());
    }

    public void calculateFine(){
        System.out.println("Fine 0 TL");
    }

    public void createBill(){
        System.out.println("Bill created.");
    }

    public void returnBook(Book b){
        System.out.println("Taking return: " + b.getTitle());
    }
}
