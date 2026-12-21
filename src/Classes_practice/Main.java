package Classes_practice;

public class Main {

    public static void main (String[] args){


        Matrix matrix = new Matrix(2,3);
        PersonId Id_1 = new PersonId("Annah", "Will", 24, "24 North Bay Street");

        matrix.setValue(0,0,5);
        matrix.setValue(1,2,4);
        matrix.printGrid();



        Id_1.getDetails();
//        Id_1.isValidName();




    }

}
