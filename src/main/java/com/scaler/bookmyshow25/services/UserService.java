package com.scaler.bookmyshow25.services;

import com.scaler.bookmyshow25.models.User;
import com.scaler.bookmyshow25.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signUp(String name, String password, String email) {
        /*
        1. Check if the user is already present with the same email id
        2. if yes, ask the user to login
        3. if not, create a new user and save it to the DB
         */

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isPresent()) {
            // throw exception
            // User already exists, please try to login
        }

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));

        return userRepository.save(user);

    }
}
