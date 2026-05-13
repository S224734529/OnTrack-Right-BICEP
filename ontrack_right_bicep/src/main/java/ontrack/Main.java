package ontrack;

public class Main {

    public static void main(String[] args) {
        OnTrackService service = new OnTrackService();

        System.out.println("OnTrack Right-BICEP Testing Project");
        System.out.println("Inbox count: " + service.viewTaskInbox("S001").size());
        System.out.println(service.submitTask("S001", "T001", "My task submission"));
        System.out.println(service.viewFeedbackStatus("S001", "T001"));
        System.out.println(service.sendTutorMessage("S001", "T001", "Can you please check my submission?"));
    }
}