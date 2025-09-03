package com.springmvc.DAO;

import com.springmvc.USER.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private Userdao userdao;
    public int createUser(user user){
        return this.userdao.saveUser(user);
    }

}
