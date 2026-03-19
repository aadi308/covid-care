package com.example.om;

public class SuspectHelp {
    String user_suspected, user_age, user_contact, user_address, suspected_contact, user_place;

    public SuspectHelp() {

    }

    public SuspectHelp(String user_suspected, String user_age, String user_contact, String user_address, String suspected_contact, String place) {
        this.user_suspected = user_suspected;
        this.user_age = user_age;
        this.user_contact = user_contact;
        this.user_address = user_address;
        this.suspected_contact = suspected_contact;
        this.user_place = place;
    }

    public String getUser_suspected() {
        return user_suspected;
    }

    public void setUser_suspected(String user_suspected) {
        this.user_suspected = user_suspected;
    }

    public String getUser_age() {
        return user_age;
    }

    public void setUser_age(String user_age) {
        this.user_age = user_age;
    }

    public String getUser_contact() {
        return user_contact;
    }

    public void setUser_contact(String user_contact) {
        this.user_contact = user_contact;
    }

    public String getUser_address() {
        return user_address;
    }

    public void setUser_address(String user_address) {
        this.user_address = user_address;
    }

    public String getSuspected_contact() {
        return suspected_contact;
    }

    public void setSuspected_contact(String suspected_contact) {
        this.suspected_contact = suspected_contact;
    }

    public String getPlace() {
        return user_place;
    }

    public void setPlace(String place) {
        this.user_place = place;
    }
}
