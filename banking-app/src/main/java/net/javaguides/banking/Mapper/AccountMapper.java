package net.javaguides.banking.Mapper;

import net.javaguides.banking.dto.AccountDTO;
import net.javaguides.banking.entity.Account;

public class AccountMapper {
    public static AccountDTO mapToDto(Account account){
        AccountDTO accountDTO = new AccountDTO(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDTO;
    }

   /*
    public static Account mapToEntity(AccountDTO accountDTO){
        Account account = new Account(
                accountDTO.getId(),
                accountDTO.getAccountHolderName(),
                accountDTO.getBalance()
        );
        return account;
    }

    */

    public static Account mapToEntity(AccountDTO accountDTO){
        Account account = new Account(
                accountDTO.id(),
                accountDTO.accountHolderName(),
                accountDTO.balance()
        );
        return account;
    }
}
