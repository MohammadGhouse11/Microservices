package net.javaguides.banking.service.impl;

import net.javaguides.banking.Mapper.AccountMapper;
import net.javaguides.banking.dto.AccountDTO;
import net.javaguides.banking.entity.Account;
import net.javaguides.banking.exception.InsufficientFundsException;
import net.javaguides.banking.exception.ResourceNotFoundException;
import net.javaguides.banking.repository.AccountRepository;
import net.javaguides.banking.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository=accountRepository;
    }

    @Override
    public AccountDTO createAccount(AccountDTO accountDTO) {
        Account account = AccountMapper.mapToEntity(accountDTO);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public AccountDTO getAccount(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User","AccountId",id)
        );
       return AccountMapper.mapToDto(account);
    }

    @Override
    public List<AccountDTO> getAllAccounts() {
        List<Account> accountList = accountRepository.findAll();
        return accountList.stream().map(AccountMapper::mapToDto).collect(Collectors.toList());
    }

    @Override
    public AccountDTO deposit(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User", "AccountId", id)
        );
        account.setBalance(account.getBalance()+amount);
        Account updatedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(updatedAccount);
    }

    @Override
    public AccountDTO withdraw(Long id,double amount) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User", "AccountId", id)
        );
        if(amount > account.getBalance()){
            throw new InsufficientFundsException("Insufficient founds");
        }
        account.setBalance(account.getBalance()-amount);
        Account updatedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(updatedAccount);
    }

    @Override
    public void deleteAccount(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User", "AccountId", id)
        );
        accountRepository.deleteById(id);
    }


}
