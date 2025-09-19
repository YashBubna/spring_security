package com.hdfclife.spring_library.spring_library.domain;

public class Member {
    private String memberId;
    private String name;

    // Default constructor (required for setter injection)
    public Member() {}

    // Setters for Setter Injection
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Member [memberId='" + memberId + '\'' + ", name='" + name + '\'' + ']';
    }
}