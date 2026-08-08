package GenericAndOptional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private List<User> userDatabase = new ArrayList<User>();

    public UserService(){

        //Gỉa lập Database có 2 user
        userDatabase.add(new User(1, "Đỗ Tuấn Nghĩa"));
        userDatabase.add(new User(2, "Trần Thanh Hà"));
    }

    //find user by id
    public Optional<User> findUserById(int id){
        return userDatabase.stream().filter(u -> u.getId() == id).findFirst();
    }
}
