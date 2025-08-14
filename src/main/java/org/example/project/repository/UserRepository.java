package org.example.project.repository;

import org.example.project.entity.Order;
import org.example.project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User>  findByUsername(String username);
   Optional<User> findById(Long id);
   void update(User user);
   void delete(Long id);
   void create(User user);
}
