package com.user.service;

import com.user.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    List<User> list = List.of(
        new User(1001L,"Anuj","9834024612"),
            new User(1002L,"Aryan","9371618886"),
            new User(1003L,"Rohan","8888786193")
    );
    @Override
    public User getUser(Long id) {
        return list.stream().filter(user -> user.getUserId().equals(id)).findAny().orElse(null);
    }
}
