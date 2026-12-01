package com.workintech.librarysystem.member;

import java.time.LocalDate;

public abstract class MemberRecord {
    private final LocalDate dateOfMembership;
    private String address;
    private String phoneNo;

    public MemberRecord(LocalDate dateOfMembership, String address, String phoneNo){
        this.dateOfMembership = dateOfMembership;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    public LocalDate getDateOfMembership() {
        return dateOfMembership;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public abstract int getMaxBookLimit();

    public void payBill(){}
}
