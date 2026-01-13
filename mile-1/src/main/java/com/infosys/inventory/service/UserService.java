package com.infosys.inventory.service;

import com.infosys.inventory.model.User;

public interface UserService {
    User register(User user);
    User findByEmail(String email);
}
