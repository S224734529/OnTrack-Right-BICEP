package ontrack;

public class Task {

    private String taskId;
    private String studentId;
    private String title;
    private String status;

    public Task(String taskId, String studentId, String title, String status) {
        this.taskId = taskId;
        this.studentId = studentId;
        this.title = title;
        this.status = status;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }
}