package DesignPattern;

// Factory chịu trách nhiệm tự động bọc Proxy cho Service
public class ServiceFactory {
    public static UserService getUserService() {
        // Tạo object gốc
        UserService realService = new UserServiceImpl();
        // Bọc Proxy xung quanh và trả về
        return new UserServiceProxy(realService);
    }
}
