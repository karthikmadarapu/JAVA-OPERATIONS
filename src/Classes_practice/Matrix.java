package Classes_practice;

public class Matrix {
    private int rows ;
    private int columns ;
    private int[][] grid;

    public Matrix(int rows, int columns){
        this.rows = rows;
        this.columns = columns;
        this.grid = new int[rows][columns];

    }

    private boolean boundaryChecker(int row, int cols){

        //It should return true only if the row is between 0 and rows - 1
        // It should return true only if the column is between 0 and cols - 1

        return row >= 0 && row < rows && cols >= 0  && cols < columns;
    }


    public void setValue(int row, int col, int value){

         // calling a boundary checker method first.
        if(boundaryChecker(row, col)){
            // if it's in the bounds then we proceed with the rest of the func
            grid[row][col] = value;
        }
        else{
            System.out.println("Invalid Position!");
        }

    }


    public void printGrid(){
        // We have two nested loops one outer loop steps through each row
        // and the inner loop steps through each column in that row
        // print the number followed by a space or a tab
        // After inner loop finishes a row, print a newline underneath as a start of new row.

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < columns; c++){
                System.out.print(grid[r][c] + "\t");//printing the tab/ space after the number
            }
            System.out.println();
        }

    }



}
