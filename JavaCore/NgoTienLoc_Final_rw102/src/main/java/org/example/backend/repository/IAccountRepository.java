package org.example.backend.repository;

import org.example.entity.Account;

import java.util.List;

public interface IAccountRepository {
    boolean checkEmailExists(String email, Integer id);

    boolean checkAccExists(String email, String password);
}
