package ontrack;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class OnTrackServiceTest {

    private OnTrackService service;

    @Before
    public void setUp() {
        service = new OnTrackService();
    }

    @Test
    public void testViewTaskInboxForValidStudent() {
        List<Task> tasks = service.viewTaskInbox("S001");
        assertEquals(2, tasks.size());
    }

    @Test
    public void testViewTaskInboxForStudentWithOneTask() {
        List<Task> tasks = service.viewTaskInbox("S002");
        assertEquals(1, tasks.size());
    }

    @Test
    public void testViewTaskInboxForUnknownStudent() {
        List<Task> tasks = service.viewTaskInbox("S999");
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testViewTaskInboxForNullStudent() {
        List<Task> tasks = service.viewTaskInbox(null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSubmitTaskWithValidInput() {
        String result = service.submitTask("S001", "T001", "Completed task content");
        assertEquals("SUBMISSION_ACCEPTED", result);
    }

    @Test
    public void testSubmitTaskWithEmptyContent() {
        String result = service.submitTask("S001", "T001", "");
        assertEquals("EMPTY_SUBMISSION", result);
    }

    @Test
    public void testSubmitTaskWithNullContent() {
        String result = service.submitTask("S001", "T001", null);
        assertEquals("EMPTY_SUBMISSION", result);
    }

    @Test
    public void testSubmitTaskWithInvalidStudent() {
        String result = service.submitTask("", "T001", "Completed task content");
        assertEquals("INVALID_STUDENT", result);
    }

    @Test
    public void testSubmitTaskWithInvalidTask() {
        String result = service.submitTask("S001", "", "Completed task content");
        assertEquals("INVALID_TASK", result);
    }

    @Test
    public void testSubmitTaskForUnknownTask() {
        String result = service.submitTask("S001", "T999", "Completed task content");
        assertEquals("TASK_NOT_FOUND", result);
    }

    @Test
    public void testSubmitTaskForAnotherStudentTask() {
        String result = service.submitTask("S002", "T001", "Completed task content");
        assertEquals("UNAUTHORISED", result);
    }

    @Test
    public void testFeedbackStatusForSubmittedTask() {
        String result = service.viewFeedbackStatus("S001", "T002");
        assertEquals("FEEDBACK_PENDING", result);
    }

    @Test
    public void testFeedbackStatusForNotSubmittedTask() {
        String result = service.viewFeedbackStatus("S001", "T001");
        assertEquals("NOT_SUBMITTED", result);
    }

    @Test
    public void testFeedbackStatusForUnknownTask() {
        String result = service.viewFeedbackStatus("S001", "T999");
        assertEquals("TASK_NOT_FOUND", result);
    }

    @Test
    public void testFeedbackStatusForUnauthorisedStudent() {
        String result = service.viewFeedbackStatus("S002", "T001");
        assertEquals("UNAUTHORISED", result);
    }

    @Test
    public void testSendTutorMessageWithValidInput() {
        String result = service.sendTutorMessage("S001", "T001", "Please check my task.");
        assertEquals("MESSAGE_SENT", result);
    }

    @Test
    public void testSendTutorMessageWithEmptyMessage() {
        String result = service.sendTutorMessage("S001", "T001", "");
        assertEquals("EMPTY_MESSAGE", result);
    }

    @Test
    public void testSendTutorMessageWithNullMessage() {
        String result = service.sendTutorMessage("S001", "T001", null);
        assertEquals("EMPTY_MESSAGE", result);
    }

    @Test
    public void testSendTutorMessageWithLongMessage() {
        String longMessage = new String(new char[251]).replace('\0', 'A');
        String result = service.sendTutorMessage("S001", "T001", longMessage);
        assertEquals("MESSAGE_TOO_LONG", result);
    }

    @Test
    public void testSendTutorMessageForUnknownTask() {
        String result = service.sendTutorMessage("S001", "T999", "Please check my task.");
        assertEquals("TASK_NOT_FOUND", result);
    }

    @Test
    public void testSendTutorMessageForAnotherStudentTask() {
        String result = service.sendTutorMessage("S002", "T001", "Please check my task.");
        assertEquals("UNAUTHORISED", result);
    }

    @Test
    public void testSubmissionCountIncreasesAfterValidSubmission() {
        int before = service.getSubmissionCount();
        service.submitTask("S001", "T001", "Completed task content");
        int after = service.getSubmissionCount();

        assertEquals(before + 1, after);
    }

    @Test
    public void testMessageCountIncreasesAfterValidMessage() {
        int before = service.getMessageCount();
        service.sendTutorMessage("S001", "T001", "Please check my task.");
        int after = service.getMessageCount();

        assertEquals(before + 1, after);
    }
}