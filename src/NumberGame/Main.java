package NumberGame;

import java.util.*;
public class Main {

    public static void main(String[] args){
        int res;

        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------NUMBER GAME----------");

        System.out.println("Enter Your Name");

        String name = scanner.nextLine();
        System.out.println("Hello"+ " " + name);

        System.out.println("Write num 1 and num 2 ");

        int num_1 = scanner.nextInt();
        int num_2 = scanner.nextInt();

        if(num_1 > num_2){
             res = num_1 / num_2;
        }
        else{
             res = num_1 * num_2;
        }
        System.out.println("The Final Result:  " + " " + res);









        scanner.close();
    }

}

