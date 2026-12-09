package com.vti.spring_buoi1.repository;

import com.vti.spring_buoi1.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAccountRepository extends JpaRepository<Account, Integer> {

    Account findByUsernameContains(String username);
}
