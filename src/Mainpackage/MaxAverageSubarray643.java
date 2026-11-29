package Mainpackage;

public class MaxAverageSubarray643 {
    public static double maxsubarray(int[] nums,int k){
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        int max = sum;

        for(int i=k;i<nums.length;i++){
            sum += nums[i];
            sum -= nums[i-k];

            max = Math.max(sum,max);
        }
        double avg = (double) max/k;
        return avg;
    }
    public static void main(String[] args) {
        int[] nums = {1,12,-5,-6,50,3};
        int k = 4;
        System.out.println(maxsubarray(nums,k));
    }
}
