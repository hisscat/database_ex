package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id);
    }

    public User create(User user) {
        if (userRepository.countByUsername(user.getUsername()) > 0) {
            throw new RuntimeException("用户名已存在");
        }
        userRepository.insert(user);
        return user;
    }

    public User update(Long id, User data) {
        data.setId(id);
        if (data.getPassword() != null && !data.getPassword().isEmpty()) {
            userRepository.updateWithPassword(data);
        } else {
            userRepository.update(data);
        }
        return userRepository.findById(id);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
