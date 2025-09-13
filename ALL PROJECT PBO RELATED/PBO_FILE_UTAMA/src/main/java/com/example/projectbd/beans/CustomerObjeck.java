package com.example.projectbd.beans;

public class CustomerObjeck {

    private int id;

    private String memberName;

    private String phoneNumber;

    private int totalPoint;

    public CustomerObjeck(int member, String memberName, String phoneNumber, int totalPoint) {
        this.id = member;
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
        this.totalPoint = totalPoint;
    }

    public CustomerObjeck() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getTotalPoint() {
        return totalPoint;
    }

    public void setTotalPoint(int totalPoint) {
        this.totalPoint = totalPoint;
    }
}
