package net.javaguides.banking.controller;

import net.javaguides.banking.dto.AccountDTO;
import net.javaguides.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService=accountService;
    }

    @PostMapping
    public ResponseEntity<AccountDTO> createAccount(@RequestBody AccountDTO accountDTO){
        AccountDTO account = accountService.createAccount(accountDTO);
        return  new ResponseEntity<>(account, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<AccountDTO> getAccount(@PathVariable Long id){
        AccountDTO account = accountService.getAccount(id);
        return ResponseEntity.ok(account);
    }

    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAllAccounts(){
        List<AccountDTO> allAccounts = accountService.getAllAccounts();
        return  new ResponseEntity<>(allAccounts,HttpStatus.OK);
    }

    @PutMapping("/deposit/{id}")
    public ResponseEntity<AccountDTO> depositAccount(@PathVariable Long id,@RequestBody Map<String,Double> request){
        AccountDTO deposit = accountService.deposit(id, request.get("amount"));
        return ResponseEntity.ok(deposit);
    }
    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDTO> withdrawAccount(@PathVariable Long id,@RequestBody Map<String,Double> request){
        AccountDTO withdraw = accountService.withdraw(id, request.get("amount"));
        return ResponseEntity.ok(withdraw);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account deleted Successfully: "+id);
    }
}
