package com.workintech.librarysystem.person;

import com.workintech.librarysystem.member.MemberRecord;

public class Reader extends Person{
    private final MemberRecord memberRecord;

    public Reader(long id, String name, MemberRecord memberRecord) {
        super(id, name);
        this.memberRecord = memberRecord;
    }

    public MemberRecord getMemberRecord() {
        return memberRecord;
    }

    @Override
    public String whoYouAre() {
        return "I'm a reader.";
    }
}
