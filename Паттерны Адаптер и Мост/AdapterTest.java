public class AdapterTest {
    public static void main(String[] args) {
        Client client = new Client(new EmailNotificationAdapter(new OldEmailSender()));
        
        client.NotifyUser("Адаптер работает!");
    }
}


class Client{
    private NotificationService notificationService;

    public Client(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void NotifyUser(String msg){
        notificationService.send(msg);
    }
}


class OldEmailSender{

    public void sendEmail(String text){
        System.out.println(text);
    }
}

interface NotificationService{
    void send(String msg);
}


class EmailNotificationAdapter implements NotificationService{
    private OldEmailSender emailSender;

    public EmailNotificationAdapter(OldEmailSender emailSender){
        this.emailSender = emailSender;
    }

    @Override
    public void send(String msg){
        emailSender.sendEmail(msg);
    }
}
