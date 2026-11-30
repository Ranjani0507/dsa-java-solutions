package Mainpackage;

import java.util.Arrays;

public class SortColors75 {
    public static void sortcolor(int[] nums){
        int count0=0;
        int count1=0;
        int count2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                count0++;
            }
           else if(nums[i] == 1){
                count1++;
            }
            else{
                count2++;
            }
        }
        int i=0;
        for(int j=0;j<count0;j++){
            nums[i] = 0;
            i++;
        }
        for(int j=0;j<count1;j++){
            nums[i] = 1;
            i++;
        }
        for(int j=0;j<count2;j++){
            nums[i] = 2;
            i++;
        }
    }
    public static void main(String[] args){
     int[] nums = {2,0,2,1,1,0};
     sortcolor(nums);
        System.out.println(Arrays.toString(nums));
    }
}
