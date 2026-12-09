package com.vti.spring_buoi1.controller;

import com.vti.spring_buoi1.entity.Account;
import com.vti.spring_buoi1.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AccountController {

    @Autowired
    private IAccountService accountService;

    @GetMapping("api/v1/accounts")
    public List<Account> findAll() {
        return accountService.findAll();
    }

    @GetMapping("api/v1/accounts/{id}")
    public Account findById(@PathVariable Integer id) {
        return accountService.findById(id);
    }

    @GetMapping("api/v1/accounts/search")
    public Account findByUsername(@RequestParam(name = "username") String username) {
        return accountService.findByUsername(username);
    }

    @DeleteMapping("api/v1/accounts/{id}")
    public void deleteById(@PathVariable Integer id) {
        accountService.deleteById(id);
    }

    @PostMapping("api/v1/accounts")
    public void create(@RequestBody Account account) {
        accountService.create(account);
    }

    @PutMapping("api/v1/accounts/{id}")
    public void update(@PathVariable Integer id, @RequestBody Account accountUpdate) {
        accountService.update(id, accountUpdate);
    }
}
