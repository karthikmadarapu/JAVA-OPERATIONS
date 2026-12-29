package bank;

public class Main {
    public static  void  main(String [] args){

        Account acc_1 = new Account("1", "Michelle", 200);
        // Record generates the toString for free
        System.out.println(acc_1);

        // Execution of try catch block

        try{
            Account acc_2  = new Account("2", "margret", -199);
            System.out.println("Created" + acc_2);
        }
        catch(IllegalArgumentException e){
            System.out.println("Failed to create an Account: " + e.getMessage());
        }



    }
}
