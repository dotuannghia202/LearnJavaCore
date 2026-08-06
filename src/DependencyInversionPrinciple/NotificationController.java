package DependencyInversionPrinciple;

public class NotificationController {

    //Phụ thuộc vào interface, không phụ thuoc vào class con
    private final MessageService messageService;

    //Dependency Injection
    public NotificationController(MessageService messageService) {
        this.messageService = messageService;
    }

    public void send(String message){
        //Gọi hàm thông qua interface
        messageService.sendMessage(message);
    }
}
