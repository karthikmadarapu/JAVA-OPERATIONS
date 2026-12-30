package bank;

public record Account(String id, String owner, double balance) {

    // Compact Constructor
    public Account {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("user id cannot be null or empty!");
        }
        if(owner == null || owner.isBlank()){
            throw new IllegalArgumentException("owner cannot be null or empty must be a name");
        }

        if(balance < 0){
            throw new IllegalArgumentException("No balance can be negative!");
        }
    }


    public Account withdraw(double amount) throws InsufficientFundsException {
        if(amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be in positive.");
        if(amount > balance){
            throw new InsufficientFundsException("Insufficient funds: available " + balance);
        }
        return new Account(id, owner , balance - amount);
    }

    public Account deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        return new Account(id, owner, balance + amount);
    }




}
