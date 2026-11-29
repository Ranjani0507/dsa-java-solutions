package Mainpackage;

public class HighestAltitude1732 {
    public static int largest(int[] nums){
        int altitudes = 0;
        int highest = 0;
        for(int i=0;i<nums.length;i++){
            altitudes += nums[i];
            highest = Math.max(altitudes,highest);
        }
        return highest;
    }
    public static void main(String[] args) {
        int[] nums = {-4,-3,-2,-1,4,3,2};

        System.out.println(largest(nums));
    }
}
