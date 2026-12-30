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



    public void transfer(String fromId, String toId, double amount) throws InsufficientFundsException {
        try{
            if(fromId.equals(toId)){
                throw new IllegalArgumentException("Cannot transfer to the same account.");
            }
            Account sender = find(fromId);
            Account receiver = find(toId);
            Account updatedSender = sender.withdraw(amount);
            Account updatedReceiver = receiver.deposit(amount);

            accounts.put(fromId, updatedSender);
            accounts.put(toId, updatedReceiver);
        }
        catch(InsufficientFundsException e){
            throw new TransferFailedException(
                "Transfer failed from " +  fromId + "to"  + toId + "for amount" + amount, e
            );
        }
        finally{
            System.out.println("transfer attempted: " + fromId + "->" + toId);
        }
    }
}
