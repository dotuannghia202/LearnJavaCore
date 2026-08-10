import ReflectionAnnotation.DependencyInjector;
import ReflectionAnnotation.User;

public class Main {
    public static void main(String[] args) {

        // 1. Khởi tạo đối tượng User bình thường
        User user = new ReflectionAnnotation.User();

        // Kiểm tra ban đầu: Biến greeting chưa được gán giá trị nên sẽ bằng null
        System.out.println("Trước khi Inject: " + user.getGreeting()); // Output: null

        System.out.println("--------------------------------------------------");

        // 2. Đưa đối tượng User vào khung tiêm dữ liệu (DependencyInjector)
        DependencyInjector.inject(user);

        // 3. Kiểm tra lại: Biến greeting đã tự động được nạp giá trị từ Annotation!
        System.out.println("Sau khi Inject : " + user.getGreeting()); // Output: Hello World từ Reflection!
    }
}