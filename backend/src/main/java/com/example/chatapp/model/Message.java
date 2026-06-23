package com.example.chatapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "messages")
public class Message {
  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;
    private String receiver;
    private String content;

    private LocalDateTime timeStamp;

    public Message(){}

    public Long getId()
    {
        return id;
    }

    public String getSender(){
        return sender;
    }
    public void setSender(String sender){
        this.sender=sender;
    }

    public String getReceiver(){
      return receiver;
    }
    public void setReceiver(String receiver){
        this.receiver= receiver;
    }

    public String getContent(){
        return content;
     }
    public void setContent(String content){
        this.content=content;
    }

    public LocalDateTime getTimeStamp(){
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp){
        this.timeStamp=timeStamp;
    }



}
