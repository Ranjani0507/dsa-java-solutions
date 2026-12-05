package Mainpackage;

import java.util.HashMap;

public class DivideArray2206 {
    public static boolean divideEqually(int[] nums){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(int i:map.values())
        {
        if(i%2 != 0) {
        return false;
        }

        }
        return true;
    }
    public static void main(String[] args){
         int[] nums = {3,2,3,2,2,2};
        System.out.println(divideEqually(nums));
    }
}
