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




}
