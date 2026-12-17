package animals;

public class Animal {


     String name;

    public Animal(String name){
        this.name = name;
    }


    public void eat(){
        System.out.println(name + "is eating.");

    }

    public void kill(){
        System.out.println(name + " " +"got killed by Asteroid");
    }
}
