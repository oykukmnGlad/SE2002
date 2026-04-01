interface IMessageService {
    void send(String msg);
}

class GmailService implements IMessageService {
    @Override
    public void send(String msg) { 
        System.out.println("Gmail gönderildi: " + msg); 
    }
}

class SmsService implements IMessageService {
    @Override
    public void send(String msg) { 
        System.out.println("SMS gönderildi: " + msg); 
    }
}

public class Notification {
    private IMessageService messageService;

    public Notification(IMessageService messageService) {
        this.messageService = messageService;
    }

    public void notify(String message) {
        messageService.send(message);
    }
}