package net.javaguides.banking.service;

import net.javaguides.banking.dto.AccountDTO;

import java.util.List;

public interface AccountService {

    AccountDTO createAccount(AccountDTO accountDTO);

    AccountDTO getAccount(Long id);

    List<AccountDTO> getAllAccounts();

    AccountDTO deposit(Long id,double amount);

    AccountDTO withdraw(Long id, double amount);

    void deleteAccount(Long id);
}
