package com.yash.shoppingapp.service;

import com.yash.shoppingapp.model.User;

import java.util.List;

public interface UserService {
    User create(User user);
    User update(Long id, User user);
    void delete(Long id);
    User getById(Long id);
    List<User> listAll();
}
