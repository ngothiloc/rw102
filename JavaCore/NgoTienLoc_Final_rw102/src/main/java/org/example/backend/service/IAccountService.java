package org.example.backend.service;

import org.example.entity.Account;

import java.util.List;

public interface IAccountService {
    boolean checkEmailExists(String email, Integer id);

    boolean checkAccExists(String email, String password);
}
