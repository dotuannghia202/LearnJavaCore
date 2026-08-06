package DependencyInversionPrinciple;

// Low-level module 1
public class SmsService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sms đang được gửi với nội dung: "+message);
    }
}
