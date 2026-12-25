package Classes_practice;

public class Money {

    private char curr1 = '$';
    private char curr2 = '#';

    private String name;
    private int id;
    private double balance;

    public Money(String name, int id, char curr1 , char curr2, double startingBalance){
        this.name = name;
        this.id = id;
        this.curr1 = curr1;
        this.curr2 = curr2;
        this.balance = startingBalance;
    }

    public void transaction(double amount, boolean usePrimaryCurrency ){

        char activeCurrency = usePrimaryCurrency ? this.curr1 : this.curr2;
        this.balance += amount;
        System.out.println("Account Name: " + this.name + "ID:  " + this.id);
        System.out.println("TRANSACTION: " + activeCurrency + amount);
        System.out.println("Balance: "  + activeCurrency + this.balance);
    }


    public double getBalance(){
        return this.balance;
    }
}
