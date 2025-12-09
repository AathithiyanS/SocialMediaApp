package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
   // static long id = 1;
    private long messageId;
    private long senderId;
    private long receiverId;
    private String content;
    private LocalDateTime timestamp;

    public Message(long senderId, long receiverId, String content) {
      //  this.messageId = id++;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
      //  this.timestamp = LocalDateTime.now();
    }
    public Message(long messageId,long senderId, long receiverId, String content,LocalDateTime timestamp) {
    	 this.messageId = messageId;
    	this.senderId = senderId;
    	this.receiverId = receiverId;
    	this.content = content;
    this.timestamp=timestamp;
    }
    
    public void setMessageId(long messageId) {
		this.messageId = messageId;
	}

	public long getMessageId() {
        return messageId;
    }

    public long getSenderId() {
        return senderId;
    }

    public void setSenderId(long senderId) {
        this.senderId = senderId;
    }

    public long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(long receiverId) {
        this.receiverId = receiverId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTimestamp() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
	    return timestamp.format(formatter);
	}

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
