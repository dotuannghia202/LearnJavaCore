package DesignPattern;

// Tạo class AppConfig Singleton
public class AppConfig {
    // 1. Biến static giữ instance duy nhất
    private static AppConfig instance;
    private String appName;

    // 2. Private Constructor: Cấm bên ngoài 'new AppConfig()'
    private AppConfig(){
        this.appName = "Hệ thống quản lý Spring Boot";
    }

    // 3.Hàm toàn cục để lấy instance
    public static AppConfig getInstance(){
        if(instance == null){
            instance = new AppConfig(); // Khởi tạo một lần duy nhất
        }
        return instance;
    }

    public String getAppName(){
        return appName;
    }

    public void setAppName(String appName){
        this.appName = appName;
    }
}
