package org.example.backend.controller;


import org.example.backend.service.IAccountService;
import org.example.backend.service.impl.AccountServiceImpl;
import org.example.entity.Account;

import java.util.List;

public class AccountController{
    private IAccountService service;

    public AccountController() {
        this.service = new AccountServiceImpl();
    }

    public boolean checkEmailExists(String email, Integer id) {
        return service.checkEmailExists(email, id);
    }

    public boolean checkAccExists(String email, String password) {
        return service.checkAccExists(email, password);
    }

}
