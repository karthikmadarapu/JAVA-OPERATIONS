package bank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Bank {

    private final Map<String, Account> accounts = new HashMap<>();

    public void open(Account a){
        if( a == null){
            throw new IllegalArgumentException("Account cannot be null. ");
        }
        if(accounts.containsKey(a.id())){
            throw new IllegalArgumentException("Account with ID " + a.id()+ "already exists. ");
        }
        accounts.put(a.id(), a);
    }
    public Account find (String id){
        Account account = accounts.get(id);
        if(account == null){
            throw new AccountNotFoundException("Account not found: " + id);
        }
        return account;
    }

    public void withdraw(String id, double amount) throws InsufficientFundsException{
        Account current = accounts.get(id);
        Account updated = current.withdraw(amount);
        accounts.put(id, updated);
    }
}
