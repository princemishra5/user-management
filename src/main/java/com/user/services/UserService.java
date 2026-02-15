package com.user.services;

import com.user.dto.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private List<User> users = new ArrayList<>();

    public void addUser(User user){
        validateExisting(user);
        users.add(user);
    }

    public List<User> getAllUsers(){
        List<User> res = new ArrayList<>();
        for(User u: users){
            User newUser = new User();
            newUser.setName(u.getName());
            newUser.setEmail(u.getEmail());
            newUser.setPhone(u.getPhone());

            res.add(newUser);
        }

        return res;
    }

    public User getUser(String phone){
        for(User user: users){
            if(user.getPhone().equals(phone)){
                return user;
            }
        }

        throw new RuntimeException("User not found");
    }

    private void validateExisting(User user) {

        if(user.getPhone().isBlank()){
            throw new RuntimeException("User phone cannot be empty");
        }
        if(user.getName().isBlank()){
            throw new RuntimeException("Username cannot be empty");
        }


        for(User u: users){
            if(u.getPhone().equals(user.getPhone())){
                throw new RuntimeException("User already exists!");
            }
        }
    }
}
