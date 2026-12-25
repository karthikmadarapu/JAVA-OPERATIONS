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

        System.out.println("Game of three if random draw between 1-10(STRING ME AWAY) 11-20(TIC TAC TOE) 21-30(NUMBER DUNGEON)");
        System.out.println("Random Draw");
        int draw  = random.nextInt(30) + 1;

        System.out.println("Your Random Draw is:  " + draw);

        if(draw >= 1 && draw <= 10){
            programA(scanner);
        } else if (draw >= 11 && draw<=20) {

            programB(scanner, name);

        }else{
            programC(scanner, random);
        }




    }

    public static void programA(Scanner scanner){
        System.out.print("""
                
                --------------------------------------------
                
                              STRING ME AWAY
               
                --------------------------------------------
                """);

        System.out.println("Enter a single letter (A-Z):  ");
        // chalet : char+letter short form
        char chalet = scanner.next().toUpperCase().charAt(0);

        String matchedWord = getForLetter(chalet);

        System.out.println(chalet + " " + "is for" + " " + matchedWord);
    }

    public static void programB(Scanner scanner,  String name){
        System.out.println("Welcome to TIC TAC TOE");
        char [][] board = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
        };

        char currentPlayer = 'X';
        // Print the initial Board
        printBoard(board);
        //Asking the player for the move
        System.out.print("Player " +  currentPlayer + ", choose a spot between (1-9): ");
        int move = scanner.nextInt();
        // why it is move -1 is because we user or the visual ui is 1-9 but the
        // machine code understands it as 0-8 so if the user or us gives 9 technically it is 8 so 9 - 1 is 8.
        // and why it is / 3 because i we select 1 we need to place it inside the first position because 1-1 is 0 so
        // and zero is / 3 is zero 0 and anything that is getting divided by 3 contains 0 will eventually placed inside the first row
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;

        //next step is to mark the move inside the board

        if(board[row][col] != 'X' && board[row][col] != 'O'){
            board[row][col] = currentPlayer;
        }
        else{
            System.out.println("Spot Already Taken!");
        }

        printBoard(board);
    }
    public static void programC(Scanner scanner, Random random){

        System.out.print("""
                --------------------------------
                        NUMBER DUNGEON
                --------------------------------
                """);
        System.out.println("CHOOSE A VALID NUMBER FROM (1 TO 50): ");
        int uiInput = scanner.nextInt();

        int random_draw = random.nextInt(50) + 1;

        System.out.println("Your Shot was: " + " " + uiInput);

        System.out.println("Your Random Draw is:  " + random_draw);

    }


    public static String getForLetter(char letter){
        switch(letter){
            case 'A' : return "Andrew Tate";
            case 'B' : return "Billionaire";
            case 'C' : return "Cash Flow";
            case 'D' : return "Dana White";
            case 'E' : return "Equity";
            case 'F' : return "Fight Club";
            case 'G' : return "Giant";
            case 'H' : return "Hitler";
            case 'I' : return "Invincible";
            case 'J' : return "Jack Of All Trades";
            case 'K' : return "Knowledge";
            case 'L' : return "Loser";
            case 'M' : return "Money";
            case 'N' : return "Narcissist";
            case 'O' : return "Odin";
            case 'P' : return "Power";
            case 'Q' : return "Quality";
            case 'R' : return "Ritual";
            case 'S' : return "Strength";
            case 'T' : return "Tank";
            case 'U' : return "Unique";
            case 'V' : return "Virtue";
            case 'W' : return "War";
            case 'X' : return "Xerxes";
            case 'Y' : return "Young";
            case 'Z' : return "Zherka";
            default: return "Mystery Word Not Added Yet";


        }
    }

    public static void printBoard(char[][] board){
        System.out.println();
        for(int r = 0; r < 3; r++){
            System.out.println(" " + board[r][0] + " | " +  board[r][1] + " | " +  board[r][2] );
            if(r < 2){
                System.out.println(" ---+---+---");
            }

        }
        System.out.println();
    }

}

