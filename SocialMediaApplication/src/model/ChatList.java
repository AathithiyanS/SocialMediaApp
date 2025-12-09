package model;

public class ChatList {
       long chatId;
       long user1Id;
       long user2Id;
       
	   public ChatList(long user1Id, long user2Id) {
		this.user1Id = user1Id;
		this.user2Id = user2Id;
	   }
	   
	   public ChatList(long chatId, long user1Id, long user2Id) {
		   this.chatId = chatId;
		   this.user1Id = user1Id;
		   this.user2Id = user2Id;
	   }

	   public long getChatId() {
		   return chatId;
	   }

	   public void setChatId(long chatId) {
		   this.chatId = chatId;
	   }

	   public long getUser1Id() {
		   return user1Id;
	   }

	   public void setUser1Id(long user1Id) {
		   this.user1Id = user1Id;
	   }

	   public long getUser2Id() {
		   return user2Id;
	   }

	   public void setUser2Id(long user2Id) {
		   this.user2Id = user2Id;
	   }
       
	   
       
}
