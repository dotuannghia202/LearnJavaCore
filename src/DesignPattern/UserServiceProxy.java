package DesignPattern;

// Proxy Object
public class UserServiceProxy implements UserService {

    // Giữ tham chieu đến đối tượng thực tế
    private final UserService realUserService;

    public UserServiceProxy(UserService realUserService) {
        this.realUserService = realUserService;
    }

    @Override
    public void createUser(String username){
        // 1. Logic bổ sung trước khi gọi hàm gốc (before advice)
        System.out.println("[PROXY LOG] >>> Bắt đầu Transaction CSDL...");
        System.out.println("[PROXY LOG] >>> [LOGIC AOP] Bắt đầu gọi hàm createUser() lúc " + System.currentTimeMillis());

        try {
            // 2. Gọi hàm gốc cua object thực te
            realUserService.createUser(username);

            // 3. Logic bổ sung sau khi khởi chajy thành công (After Returning)
            System.out.println("[Proxy log] >>> Commit Transaction thành công!");
        } catch (Exception e) {
            // 4. Logic xử lý khi có lỗi (After throwing - rollback)
            System.out.println("[PROXY LOG] >>> Có lỗi xảy ra! Rollback Transaction!");
            throw e;
        } finally {
            System.out.println("[PROXY LOG] >>> [LOGIC AOP] Hàm createUser() chạy xong!\n");
        }
    }
}
