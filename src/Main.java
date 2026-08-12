import DesignPattern.AppConfig;
import DesignPattern.ServiceFactory;
import DesignPattern.UserService;
import ReflectionAnnotation.DependencyInjector;
import ReflectionAnnotation.User;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. KIỂM TRA SINGLETON PATTERN ===");
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        System.out.println("Tên ứng dụng: " + config1.getAppName());

        // Kiểm tra xem 2 biến có trỏ cùng vào 1 ô nhớ trên RAM không
        System.out.println("config1 và config2 có cùng ô nhớ? " + (config1 == config2));
        // Output: true (Chắc chắn là 1 đối tượng duy nhất)


        System.out.println("\n=== 2. KIỂM TRA PROXY PATTERN (AOP & TRANSACTION) ===");

        // Lấy UserService ra từ Factory (đã được tự động bọc Proxy)
        UserService userService = ServiceFactory.getUserService();

        // Gọi hàm bình thường như không có chuyện gì xảy ra!
        userService.createUser("nguyen_van_an");
    }
}