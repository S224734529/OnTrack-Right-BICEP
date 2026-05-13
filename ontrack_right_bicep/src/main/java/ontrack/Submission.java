package ontrack;

public class Submission {

    private String taskId;
    private String studentId;
    private String content;
    private boolean accepted;

    public Submission(String taskId, String studentId, String content, boolean accepted) {
        this.taskId = taskId;
        this.studentId = studentId;
        this.content = content;
        this.accepted = accepted;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getContent() {
        return content;
    }

    public boolean isAccepted() {
        return accepted;
    }
}