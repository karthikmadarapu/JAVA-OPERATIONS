package animals;

public class Cat extends Animal {

    public Cat(String name){
        super(name);
    }

    public void meow(){
        System.out.println(name + " " + "says: meow meow");

    }

}
