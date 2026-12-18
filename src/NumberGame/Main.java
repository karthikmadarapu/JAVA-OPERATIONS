package NumberGame;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;
public class Main {

    public static void main(String[] args){
        int res;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String banner = """
                =========================================
                
                              NUMBER GAME
                
                =========================================
                ENTER YOU DETAILS ( NAME AND AGE )
                """;
        System.out.println(banner);
        System.out.print("Enter your name:  ");
        String name = scanner.nextLine();

        System.out.print("Enter your age:  ");
        int age = scanner.nextInt();
        // Route the user to different helper methods according to age.
        if(age < 18){
            playSimpleGame(scanner, name);
        }
        else{
            playComplexGame(scanner , name, random);
        }












        scanner.close();
    }



    //GAME 1 : UNDER 18

    public static void playSimpleGame(Scanner scanner, String name){
        System.out.println("""
                
                ------------------------------------------
                
                 %s  WELCOME TO JUNIOR GAME MODE!
                
                ------------------------------------------
                SELECT ONE NUMBER FROM (1 TO 4)
                1. ADDITION( + )
                2. SUBTRACTION( - )
                3. MULTIPLICATION ( x )
                4. DIVISION ( / )
                
                """.formatted(name.toUpperCase()));

        System.out.print("CHOOSE MODE FROM ( 1 TO 4)");
        int modeSelect = scanner.nextInt();

        System.out.print("ENTER NUMBER 1: ");
        int num_1 = scanner.nextInt();

        System.out.print("ENTER NUMBER 2: ");
        int num_2 = scanner.nextInt();


        double result = switch(modeSelect) {
            case 1 -> num_1 + num_2;
            case 2 -> num_1 - num_2;
            case 3 -> num_1 * num_2;
            case 4 -> {
                if(num_2 == 0){
                    System.out.println("ERROR CANNOT DIVIDE BY ZERO !");
                    yield 0.0;
                }
                yield num_1 / num_2;

            }
            default -> {
                System.out.println("INVALID OPTION!");
                yield 0.0;
            }

        };

        System.out.println("FINAL RESULT: " + result);



    }



    // GAME 2: IF USER IS 18+++

    private static void playComplexGame(Scanner scanner, String name, Random random) {

        System.out.println("Random Draw");
        int draw  = random.nextInt(30) + 1;

        System.out.print("Your Random Draw is:  " + draw);

        if(draw >= 1 && draw <= 10){
            programA();
        } else if (draw >= 11 && draw<=20) {

            programB();

        }else{
            programC();
        }



    }

}

