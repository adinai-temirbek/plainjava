// File: MainApp.java
public class MainApp {
    public static void main(String[] args) {
        String type = "sms";
        MessageSender sender;

        if ("sms".equalsIgnoreCase(type)) {
            sender = new SmsMessageSender();
        } else {
            sender = new EmailMessageSender();
        }

        NotificationService service = new NotificationService(sender);
        service.notifyUser("user@example.com", "Welcome!");
    }
}
