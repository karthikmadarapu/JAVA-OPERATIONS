package Classes_practice;

public class Main {

    public static void main (String[] args){


        Matrix matrix = new Matrix(2,3);
        Money ACC_1 = new Money("Mark", 1, '$', '#', 100);


        matrix.setValue(0,0,5);
        matrix.setValue(1,2,4);
        matrix.printGrid();



        ACC_1.transaction(150, true);







    }

}
