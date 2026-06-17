package Video10.service;

import Video10.entity.User;
import Video10.exception.NotFoundException;
import Video10.model.dto.UserDto;
import Video10.model.mapper.UserMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserServiceImpl implements UserService{
    private static ArrayList<User> users = new ArrayList<User>();

    static{
        users.add(new User(1, "Nguyen Quoc Cuong1","cuongnq30@viettel.com1","03632804361","avatar.img1","1231"));
        users.add(new User(2, "Nguyen Quoc Cuong2","cuongnq30@viettel.com2","03632804362","avatar.img2","1232"));
        users.add(new User(3, "Nguyen Quoc Cuong3","cuongnq30@viettel.com3","03632804363","avatar.img3","1233"));
        users.add(new User(4, "Nguyen Quoc Cuong4","cuongnq30@viettel.com4","03632804364","avatar.img4","1234"));
    }

    @Override
    public List<UserDto> getListUser() {
        List<UserDto> result = new ArrayList<UserDto>();
        for (User user : users){
            result.add(UserMapper.toUserDto(user));
        }
        return result;
    }

    @Override
    public UserDto getUserById(int id) {
        for (User user : users){
            if (user.getId() == id) {
                return UserMapper.toUserDto(user);
            }
        }
        throw new NotFoundException("User khong ton tai trong he thong");
    }

    @Override
    public List<UserDto> searchUser(String keyword) {
        List<UserDto> result = new ArrayList<>();
        for (User user : users) {
            if (user.getName().contains(keyword)) {
                result.add(UserMapper.toUserDto(user));
            }
        }
        return result;
    }
}
