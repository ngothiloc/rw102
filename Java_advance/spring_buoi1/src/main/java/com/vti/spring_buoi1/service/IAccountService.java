package com.vti.spring_buoi1.service;

import com.vti.spring_buoi1.entity.Account;

import java.util.List;

public interface IAccountService {

    List<Account> findAll();

    Account findById(Integer id);

    Account findByUsername(String username);

    void deleteById(Integer id);

    void create(Account account);

    void update(Integer id, Account accountUpdate);
}
