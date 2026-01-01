package com.user.model;

public class Contact {
    private Long cid;
    private String email;
    private String cname;
    private Long userId; //This contact belongs to which user so userId

    public Contact() {
    }

    public Contact(Long cid, String email, String cname, Long userId) {
        this.cid = cid;
        this.email = email;
        this.cname = cname;
        this.userId = userId;
    }

    public long getCid() {
        return cid;
    }

    public void setCid(Long cid) {
        this.cid = cid;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "cid=" + cid +
                ", email='" + email + '\'' +
                ", cname='" + cname + '\'' +
                ", userId=" + userId +
                '}';
    }
}
