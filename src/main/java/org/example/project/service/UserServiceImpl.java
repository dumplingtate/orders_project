package org.example.project.service;

import org.example.project.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public User getByUsername(String username) {
        return null;
    }

    @Override
    public User getById(long id) {
        return null;
    }
}
