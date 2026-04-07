package org.spring.service;

import org.spring.DAO.UserDAO;
import org.spring.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IuserService{
    @Autowired
    private UserDAO userDAO;
    @Override
    public int registerUser(User user) {
        int i = userDAO.saveUser(user);
        return i;
    }
}
