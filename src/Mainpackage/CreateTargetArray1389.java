package Mainpackage;

import java.util.Arrays;

public class CreateTargetArray1389 {
    public static int[] targetArray(int[] nums,int[] index){
       int size = 0;
       int arr[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){

            for(int j=size-1;j>=index[i];j--){
                arr[j+1] = arr[j];
            }
            arr[index[i]] = nums[i];
            size++;

        }
        return arr;
    }
    public static void main(String[] args){
     int[] nums = {0,1,2,3,4};
     int[] index = {0,1,2,2,1};
        System.out.println(Arrays.toString(targetArray(nums,index)));
    }
}
