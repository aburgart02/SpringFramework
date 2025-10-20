package com.lab.framework.task3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void printUserDetails(long id) {
        System.out.println("Found user: " + userRepository.findUserById(id));
    }
}