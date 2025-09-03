package com.springmvc.DAO;

import com.springmvc.USER.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
@Repository
public class Userdao {
    @Autowired
    private HibernateTemplate hibernateTemplate;

    public int saveUser(user user){
        int save = (Integer)this.hibernateTemplate.save(user);
        return save;
    }
}
