package Mainpackage;

public class JumpGame55 {
    public static boolean carjumb(int[] nums){
        int farthest = 0;
        for(int i=0;i<=farthest;i++){
            int value = i+nums[i];
            farthest = Math.max(farthest,value);


        if(farthest >= nums.length-1){
            return true;
        }}
        return false;
    }
    public static void main(String[] args) {
    int[] nums = {2, 3, 1, 1, 4};
        System.out.println(carjumb(nums));
    }
}
