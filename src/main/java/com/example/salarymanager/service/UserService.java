package com.example.salarymanager.service;

import com.example.salarymanager.entity.User;
import com.example.salarymanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> searchUsers(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return userRepository.findByNameContainingIgnoreCase(keyword);
        }
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public String saveUser(User user) {
        // Trường hợp thêm mới
        if (user.getId() == null) {
            if (userRepository.existsByName(user.getName())) {
                return "Error while creating User: Unable to create. A User with name " + user.getName() + " already exist.";
            }
        } 
        // Trường hợp cập nhật
        else {
            User existingUser = userRepository.findById(user.getId()).orElse(null);
            if (existingUser != null && !existingUser.getName().equals(user.getName()) && userRepository.existsByName(user.getName())) {
                return "Error while updating User: A User with name " + user.getName() + " already exist.";
            }
        }

        userRepository.save(user);
        return "Success";
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}