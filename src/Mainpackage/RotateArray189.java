package Mainpackage;

import java.util.Arrays;

public class RotateArray189 {
    public static void rotate(int[] nums,int k){
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
           arr[(k+i)%n] = nums[i];
        }
        for(int i=0;i<n;i++){
            nums[i] = arr[i];
        }
    }
    public static void main(String[] args) {
        int[] nums = {-1, -100, 3, 99};
        int k = 2;
        rotate(nums,k);
        System.out.println(Arrays.toString(nums));
    }
}
