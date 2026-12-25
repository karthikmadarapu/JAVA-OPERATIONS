package Classes_practice;
import java.util.* ;
import java.util.regex.Pattern;

public class PersonId {

    private static final Pattern VALID_NAME_PATTERN = Pattern.compile("^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$");
    private String name;


    public PersonId(String name){
        setName(name);
    }

    public String getName(){
        if(!isValidName(this.name)){
            throw new IllegalStateException("Stored name is invalid: " + this.name);
        }
        return this.name;
    }

    public void setName(String name){

        String cleaned = normalizeName(name);
        if(!isValidName(cleaned)){
            throw new IllegalArgumentException("Invalid name: " + name);
        }
        this.name = cleaned;

    }

    public static String normalizeName(String name){
        return name == null ? null : name.trim().replaceAll("\\s+", " ");
    }



    private static boolean isValidName(String name){
        if(name == null || name.isBlank()){
            return false;
        }
        for(int i = 0; i < name.length(); i++){
            int type = Character.getType(name.charAt(i));
            if(type == Character.CONTROL|| type == Character.FORMAT || type == Character.UNASSIGNED){
                return false;
            }
        }
        return VALID_NAME_PATTERN.matcher(name).matches();
    }

    // The Equals and hashcode check if there are two person objects with same name
    // then it will point to one hashcode makes zero clashes between names and their memory storage.
    @Override
    public boolean equals(Object o){

        if(this == o) return true;
        if(! (o instanceof PersonId that) ) return false;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name);
    }


}
