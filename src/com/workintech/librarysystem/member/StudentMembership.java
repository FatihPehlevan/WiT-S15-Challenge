package com.workintech.librarysystem.member;

import java.time.LocalDate;

public class StudentMembership extends MemberRecord{

    private static final int MAX_BOOKS = 5;

    public StudentMembership(LocalDate dateOfMembership, String address, String phoneNo) {
        super(dateOfMembership, address, phoneNo);
    }

    @Override
    public int getMaxBookLimit() {
        return MAX_BOOKS;
    }
}
