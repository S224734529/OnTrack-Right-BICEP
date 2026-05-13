package ontrack;

public class Message {

    private String taskId;
    private String senderId;
    private String messageText;

    public Message(String taskId, String senderId, String messageText) {
        this.taskId = taskId;
        this.senderId = senderId;
        this.messageText = messageText;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getMessageText() {
        return messageText;
    }
}