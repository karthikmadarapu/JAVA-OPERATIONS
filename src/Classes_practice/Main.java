package Classes_practice;

import java.util.* ;

public class Main {

    public static void main (String[] args){


        int [] integ = new int[4];
        integ[0] = 24;
        System.out.println(Arrays.toString(integ));
        // int [] integer creates a new array object values of 4 zeros inside them !

        int [] num = {14, 72, 3, 99, 45};
        System.out.println(findMax(num));


        System.out.println(Arrays.toString(sortEven(num)));











    }



    // finding the maximum value in Array of integers

    public static int findMax(int [] nums){
        int high = nums[0];
        for(int i=0; i < nums.length; i++){
            if(high < nums[i]) {
                high = nums[i];
            }
        }
        return high ;
    }


    public static int[] sortEven(int[] num){
      int count = 0;
      for(int n: num) {
          if(n % 2 == 0) count++;
      }

      int [] arr = new int [count];
      int idx = 0;
      for (int n: num){
          if(n % 2 == 0){
              arr[idx++] = n;
          }
      }

      return arr;
    }

}
