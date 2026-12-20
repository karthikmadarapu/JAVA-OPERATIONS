package Classes_practice;

public class PersonId {
    private String firstName;
    private  String lastName;
    private int age;
    private String address;

    public PersonId(String firstName, String lastName, int age, String address){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.address = address;
    }

    public void getDetails(){
        String fullName = (firstName + " " + lastName);
        System.out.println(fullName + " " + "is" + age + " years old");
        System.out.println(fullName + "lives at" + " " + address);

    }

}
