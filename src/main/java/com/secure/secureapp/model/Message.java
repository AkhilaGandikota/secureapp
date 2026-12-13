package com.secure.secureapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "message")   // ✅ ensures correct table mapping
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;
    private String receiver;

    @Column(length = 1000)  // ✅ allows longer messages
    private String content;

    private boolean viewed;

    // ✅ Default constructor (VERY IMPORTANT)
    public Message() {
    }

    // ✅ Getters

    public Long getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getContent() {
        return content;
    }



    public boolean isViewed() {
        return viewed;
    }

    public void setViewed(boolean viewed) {
        this.viewed = viewed;
    }

    // ✅ Setters

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public void setContent(String content) {
        this.content = content;
    }


}