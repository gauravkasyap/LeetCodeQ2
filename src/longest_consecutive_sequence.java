import java.util.Arrays;

public class longest_consecutive_sequence {
    public int longestConsecutive(int[] nums) {
         int result = 0;
        Arrays.sort(nums);
         for (int i=0; i<nums.length; i++){
             int n =nums[i];
             int count =0;
             for (int j =i; j<nums.length;j++){
                 if (n==nums[j]) {
                     n =n+1;
                    count++;
                 }
             }
             result =  Math.max(result,count);
         }
        return  result;
    }

    public static void main(String[] args) {
      longest_consecutive_sequence longestConsecutiveSequence = new longest_consecutive_sequence();
      int[] nums = {1,2,6,7,8};

        System.out.println(longestConsecutiveSequence.longestConsecutive(nums));
    }
}
