package org.example.project.service;

import org.example.project.entity.User;

public interface UserService {
   User getByUsername(String username);
   User getById(long id);


}
