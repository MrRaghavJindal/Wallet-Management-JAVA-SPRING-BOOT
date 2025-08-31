package com.example.wallet_management.reposervice;

import com.example.wallet_management.model.User;
import com.example.wallet_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;
@Service
public class UserRepoService {

    private final UserRepository userRepository;

    public UserRepoService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findUserById(Long id) {
        return userRepository.findUserForUpdate(id);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
    
}
