import GenericAndOptional.BaseResponse;
import GenericAndOptional.User;
import GenericAndOptional.UserService;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        UserService userService = new UserService();

        System.out.println("=== KỊCH BẢN 1: TÌM THẤY USER (ID = 1) ===");
        // 1. Dùng .map() để biến đổi User thành String (Tên User) nếu tồn tại
        Optional<User> optUser1 =  userService.findUserById(1);

        // 1. Dùng .map() để biến đổi User thành String (Tên User) nếu tồn tại
        Optional<String> userName = optUser1.map(User::getName);

        // 2. Dùng .orElse(): Nếu không có dữ liệu thì lấy giá trị mặc định
        String name1 = userName.orElse("anonymous user");
        System.out.println("Tên tìm được: " + name1);

        //Đóng gói vào response
        BaseResponse<User> resSuccess = BaseResponse.success(optUser1.get());
        System.out.println("Response API: " + resSuccess);

        System.out.println("\n=== KỊCH BẢN 2: KHÔNG TÌM THẤY USER (ID = 99) ===");
        Optional<User> userOpt2 = userService.findUserById(99);

        // Dùng .orElse() để lấy giá trị mặc định
        User defaultUser = userOpt2.orElse(new User(0, "User Mặc Định"));
        System.out.println("Kết quả với orElse: " + defaultUser);


        System.out.println("\n=== KỊCH BẢN 3: NÉM NGOẠI LỆ NẾU KHÔNG TÌM THẤY (.orElseThrow) ===");
        try {
            // .orElseThrow(): Nếu trống rỗng thì NÉM LỖI NGAY LẬP TỨC (Rất hay dùng trong Spring Boot)
            User user = userService.findUserById(99)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy User với ID = 99 trong hệ thống!"));

        } catch (RuntimeException e) {
            System.err.println("Lỗi bắt được: " + e.getMessage());

            // Đóng gói lỗi vào BaseResponse
            BaseResponse<User> responseError = BaseResponse.error(404, e.getMessage());
            System.out.println("Response API Lỗi: " + responseError);
        }
    }
}