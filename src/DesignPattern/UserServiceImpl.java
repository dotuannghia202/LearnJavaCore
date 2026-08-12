package DesignPattern;

// Real object
public class UserServiceImpl implements UserService {
    @Override
    public void createUser(String username){
        System.out.println(" [LOGIC CHÍNH] -> Đang thêm user '" + username + "' vào Database...");
    }
}
