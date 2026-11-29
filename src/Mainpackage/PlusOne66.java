package Mainpackage;

import java.util.Arrays;

public class PlusOne66 {
    public static int[] plusone(int[] nums){
        for(int i=nums.length-1;i>=0;i--)
        {
            if(nums[i]<9){
                nums[i]=nums[i]+1;
                return nums;

            }
            else{
                    nums[i] = 0;
            }

        }
        int[] arr = new int[nums.length+1];
        arr[0] = 1;
        return arr;
    }
    public static void main(String[] args) {
   int[] nums = {9,9};
        System.out.println(Arrays.toString(plusone(nums)));
    }
}
