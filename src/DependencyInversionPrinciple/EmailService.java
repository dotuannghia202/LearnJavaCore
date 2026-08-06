package DependencyInversionPrinciple;

// Low-level module 1
public class EmailService implements MessageService{
    @Override
    public void sendMessage(String message){
        System.out.println("Email đang gửi với nội dung: "+message);
    }
}
