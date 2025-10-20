package com.lab.framework.task3;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    public String findUserById(long id) {
        return "User" + id;
    }
}