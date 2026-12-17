package animals;

public class Dog  extends Animal {

    public Dog(String name){
        super(name);
    }
    public void bark(){
        System.out.println(name + " says: Woof");
    }
    @Override
    public void eat(){
        System.out.println(name + "is chewing the food");
    }

}
