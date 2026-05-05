package co.edu.usco.parcial2.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import co.edu.usco.parcial2.entity.User;
import co.edu.usco.parcial2.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Optional<User> obtenerPorUsername(String username) {
        return userRepository.findByUsername(username);
    }
}