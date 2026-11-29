package Mainpackage;

import java.util.Arrays;

public class SmallerNumbersThanCurrent1365 {
    public static int[] smallerno(int[] nums){
        int[] arr = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int count = 0;
            int current = nums[i];
            for(int j=0;j<nums.length;j++){
                if(nums[j]<current){
                    count++;
                }

            }
            arr[i] = count;
        }
        return arr;
    }
    public static void main(String[] args){
        int[] nums = {6,5,4,8};
        System.out.println(Arrays.toString(smallerno(nums
        )));
    }
}
