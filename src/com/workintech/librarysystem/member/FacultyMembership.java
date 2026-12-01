package com.workintech.librarysystem.member;


import java.time.LocalDate;

public class FacultyMembership extends MemberRecord{

    private static final int MAX_BOOKS = 10;

    public FacultyMembership(LocalDate dateOfMembership, String address, String phoneNo) {
        super(dateOfMembership, address, phoneNo);
    }

    @Override
    public int getMaxBookLimit() {
        return MAX_BOOKS;
    }
}
