package Classes_practice;

public class Array_1{
    String define_me;
    int counts;

    public Array_1(String define_me, int counts){
        this.counts = counts;
        this.define_me = define_me;
    }

    public int findBig(int [] nums){
        int result = nums[0];

        for(int i = 0; i < nums.length; i++){
            if(result < nums[i]){
                result = nums[i];
            }
        }
        return result;
    }


}
