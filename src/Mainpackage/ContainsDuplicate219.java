package Mainpackage;

import java.util.HashMap;

import static java.lang.Math.abs;

public class ContainsDuplicate219 {
    public static boolean containsDuplicate(int[] nums,int k){
       HashMap<Integer,Integer> lastseen = new HashMap<>();
        for(int i=0;i<nums.length;i++){
               if(lastseen.containsKey(nums[i]) && i-lastseen.get(nums[i])<=k){
                   return true;
               }
               lastseen.put(nums[i],i);
        }
        return false;
    }
    public static void main(String[] args) {
    int[] nums = {1,2,3,1,2,3};
    int k = 2;
        System.out.println(containsDuplicate(nums,k));
    }
}
