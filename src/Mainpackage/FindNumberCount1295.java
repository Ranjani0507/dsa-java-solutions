package Mainpackage;
//
//public class FindNumberCount1295 {
//    public static int findNumber(int[] nums){
//        int count = 0;
//        for(int i=0;i<nums.length;i++){
//            if(String.valueOf(nums[i]).length()%2==0){
//                count++;
//            }
//        }
//        return count;
//    }
//    public static void main(String[] args) {
//        int[] nums = {555, 901, 482, 1771};
//        System.out.println(findNumber(nums));
//    }
//}
public class FindNumberCount1295 {
    public static int findno(int[] nums){
    int count = 0;
    for(int i=0;i<nums.length;i++){
        int co = 0;
        int n = nums[i];
       while(n>0) {
           n = n/10;
           co++;
       }
       if(co%2==0){
           count++;
       }
    }
    return count;
    }
    public static void main(String[] args) {
      int[] nums = {555, 9012, 482, 1771};
        System.out.println(findno(nums));
    }
}