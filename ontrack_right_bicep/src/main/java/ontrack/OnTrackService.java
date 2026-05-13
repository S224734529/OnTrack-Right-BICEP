package ontrack;

import java.util.ArrayList;
import java.util.List;

public class OnTrackService {

    private List<Task> tasks = new ArrayList<Task>();
    private List<Submission> submissions = new ArrayList<Submission>();
    private List<Message> messages = new ArrayList<Message>();

    public OnTrackService() {
        tasks.add(new Task("T001", "S001", "Task 1.1P", "NOT_SUBMITTED"));
        tasks.add(new Task("T002", "S001", "Task 1.2P", "SUBMITTED"));
        tasks.add(new Task("T003", "S002", "Task 2.1P", "NOT_SUBMITTED"));

        submissions.add(new Submission("T002", "S001", "Initial submission content", true));
    }

    public List<Task> viewTaskInbox(String studentId) {
        List<Task> result = new ArrayList<Task>();

        if (studentId == null || studentId.trim().isEmpty()) {
            return result;
        }

        for (Task task : tasks) {
            if (task.getStudentId().equals(studentId)) {
                result.add(task);
            }
        }

        return result;
    }

    public String submitTask(String studentId, String taskId, String content) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "INVALID_STUDENT";
        }

        if (taskId == null || taskId.trim().isEmpty()) {
            return "INVALID_TASK";
        }

        if (content == null || content.trim().isEmpty()) {
            return "EMPTY_SUBMISSION";
        }

        Task task = findTask(taskId);

        if (task == null) {
            return "TASK_NOT_FOUND";
        }

        if (!task.getStudentId().equals(studentId)) {
            return "UNAUTHORISED";
        }

        submissions.add(new Submission(taskId, studentId, content, true));
        return "SUBMISSION_ACCEPTED";
    }

    public String viewFeedbackStatus(String studentId, String taskId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "INVALID_STUDENT";
        }

        if (taskId == null || taskId.trim().isEmpty()) {
            return "INVALID_TASK";
        }

        Task task = findTask(taskId);

        if (task == null) {
            return "TASK_NOT_FOUND";
        }

        if (!task.getStudentId().equals(studentId)) {
            return "UNAUTHORISED";
        }

        for (Submission submission : submissions) {
            if (submission.getTaskId().equals(taskId)
                    && submission.getStudentId().equals(studentId)) {
                return "FEEDBACK_PENDING";
            }
        }

        return "NOT_SUBMITTED";
    }

    public String sendTutorMessage(String studentId, String taskId, String messageText) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "INVALID_STUDENT";
        }

        if (taskId == null || taskId.trim().isEmpty()) {
            return "INVALID_TASK";
        }

        if (messageText == null || messageText.trim().isEmpty()) {
            return "EMPTY_MESSAGE";
        }

        if (messageText.length() > 250) {
            return "MESSAGE_TOO_LONG";
        }

        Task task = findTask(taskId);

        if (task == null) {
            return "TASK_NOT_FOUND";
        }

        if (!task.getStudentId().equals(studentId)) {
            return "UNAUTHORISED";
        }

        messages.add(new Message(taskId, studentId, messageText));
        return "MESSAGE_SENT";
    }

    public int getMessageCount() {
        return messages.size();
    }

    public int getSubmissionCount() {
        return submissions.size();
    }

    private Task findTask(String taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                return task;
            }
        }

        return null;
    }
}