import DependencyInversionPrinciple.EmailService;
import DependencyInversionPrinciple.MessageService;
import DependencyInversionPrinciple.NotificationController;
import DependencyInversionPrinciple.SmsService;

public class Main {
    public static void main(String[] args) {
        // 1. Muốn dùng Email? Tiêm EmailService vào Controller
        MessageService emailService = new EmailService();
        NotificationController controller1 = new NotificationController(emailService);
        controller1.send("Xác thực tài khoản thành công!");

        System.out.println("------------------------------------");

        // 2. Muốn đổi sang SMS? Chỉ cần tiêm SmsService vào mà KHÔNG CẦN SỬA 1 DÒNG CODE NÀO trong NotificationController!
        MessageService smsService = new SmsService();
        NotificationController controller2 = new NotificationController(smsService);
        controller2.send("Mã OTP của bạn là 123456");

//        Sau này khi lên Spring Boot:
//        Bạn thậm chí không cần gõ new EmailService() hay new NotificationController() ở hàm main nữa!
//
//                Spring Boot sẽ tự động:
//
//        Đọc Annotation @Component hoặc @Service trên EmailService.
//
//                Tự khởi tạo EmailService.
//
//                Tự động tiêm EmailService vào NotificationController nhờ Annotation @Autowired (hoặc qua Constructor).
//
//        Đó chính là Inversion of Control (IoC - Đảo ngược quyền điều khiển): Bạn nhường toàn bộ việc tạo và quản lý đối tượng cho Spring Container!
    }
}