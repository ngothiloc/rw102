package com.vti.spring_buoi1.service.impl;

import com.vti.spring_buoi1.entity.Account;
import com.vti.spring_buoi1.repository.IAccountRepository;
import com.vti.spring_buoi1.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private IAccountRepository accountRepository;

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public Account findById(Integer id) {
        return accountRepository.findById(id).get();
    }

    @Override
    public Account findByUsername(String username) {
        return accountRepository.findByUsernameContains(username);
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void create(Account account) {
        // ID được MySQL tự sinh vì Account dùng GenerationType.IDENTITY.
        // Không sử dụng ID do client gửi lên khi tạo mới.
        account.setId(null);
        accountRepository.save(account);
    }

    @Override
    public void update(Integer id, Account accountUpdate) {
        if (accountRepository.existsById(id)) {
            Account account = accountRepository.findById(id).get();

            account.setUsername(accountUpdate.getUsername());
            account.setFullName(accountUpdate.getFullName());
            account.setEmail(accountUpdate.getEmail());
            account.setCreatedDate(accountUpdate.getCreatedDate());
            account.setDepartment(accountUpdate.getDepartment());
            account.setPosition(accountUpdate.getPosition());

            accountRepository.save(account);
        } else {
            throw new RuntimeException("id ko ton tai");
        }
    }
}
