package com.user.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Long userId;
    private String name;
    private String mob;

    //Every user can have multiple contatcs
    List<Contact> contacts = new ArrayList<>();

    public User() {
    }

    public User(Long userId, String name, String mob) {
        this.userId = userId;
        this.name = name;
        this.mob = mob;

    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", mob='" + mob + '\'' +
                ", contacts=" + contacts +
                '}';
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public String getMob() {
        return mob;
    }

    public void setMob(String mob) {
        this.mob = mob;
    }
}
