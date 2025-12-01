package models;

import java.time.LocalDate;
import java.util.Objects;

public class MemberRecord {
    private String memberId;
    private MemberType type;
    private LocalDate dateOfMembership = LocalDate.now();
    private int noBooksIssued = 0;
    private int maxBookLimit = 5;
    private String name;
    private String address;
    private String phoneNo;

    public MemberRecord(String memberId, String name, MemberType type, String address, String phoneNo) {
        this.memberId = memberId;
        this.name = name;
        this.type = type;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId){
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MemberType getType() {
        return type;
    }

    public void setType(MemberType type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public LocalDate getDateOfMembership() {
        return dateOfMembership;
    }

    public void setDateOfMembership(LocalDate dateOfMembership) {
        this.dateOfMembership = dateOfMembership;
    }

    public int getNoBooksIssued() {
        return noBooksIssued;
    }

    public void setNoBooksIssued(int noBooksIssued) {
        this.noBooksIssued = noBooksIssued;
    }

    public int getMaxBookLimit() {
        return maxBookLimit;
    }

    public void setMaxBookLimit(int maxBookLimit) {
        this.maxBookLimit = maxBookLimit;
    }

    public void incBookIssued() {
        noBooksIssued++;
    }

    public void decBookIssued() {
        if (noBooksIssued > 0) {
            noBooksIssued--;
        }
    }

    public void payBill(double amount) {
        System.out.println("Bill paid " + amount + "TL");
    }

    public boolean canBorrow(){
        return noBooksIssued < maxBookLimit;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        MemberRecord that = (MemberRecord) object;
        return Objects.equals(memberId, that.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(memberId);
    }

    @Override
    public String toString() {
        return "MemberRecord{" +
                "address='" + address + '\'' +
                ", memberId='" + memberId + '\'' +
                ", type='" + type + '\'' +
                ", dateOfMembership=" + dateOfMembership +
                ", noBooksIssued=" + noBooksIssued +
                ", maxBookLimit=" + maxBookLimit +
                ", name='" + name + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                '}';
    }
}
