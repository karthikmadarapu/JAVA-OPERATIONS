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


        // Creation of Arrays in java.
        //1. Empty array with the fixed size.
        // Most common in leetcode
        int [] ars = new int [3];

        //2. PreFilled  Array where the values we already know.
        int [] arr = {10, 20, 30, 40, 50};

        //3. Anonymous array that is directly passing into the function param

        //someMethod(new int[] {1,2,3});


        int num1 = 1;
        int num2 = 20;
        System.out.println(Arrays.toString(swap(num1, num2)));

        System.out.println(num1);


        Array_1 me = new Array_1("mark", 1);

        int high  = me.findBig(arr);
        System.out.println(high);

        me.hiChad("Flash", 21);

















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


    public static int[] swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        return  new int []{a,b};
    }

}
