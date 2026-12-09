package org.example.repository;

import org.example.entity.Account;
import org.example.entity.Department;

import java.util.List;

public interface IAccountRepository {
    List<Account> findAll();
    List<Account> findByName(String name);
    Account findById(int id);
    void create(Account account);
    void createHql(Account account);
    void update(Account account, int id);
    void updateHql(Account account, int id);
    void delete(int id);
    void deleteHql(int id);
}
