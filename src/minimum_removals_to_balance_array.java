import java.util.Arrays;

public class minimum_removals_to_balance_array {
    public int minRemoval(int[] nums, int k) {
        Arrays.sort(nums);
        int max = 0;
        int n =0;
        for (int j = 0; j<nums.length; j++) {
            while ((long) nums[j]> (long) nums[n] * k) n++;
            max = Math.max(max,j-n+1);
        }
          return (nums.length-max);
    }
    public static void main(String[] args) {
      minimum_removals_to_balance_array minimumRemovalsToBalanceArray = new minimum_removals_to_balance_array();
      int[] nums = {8};
      int k = 1;
        System.out.println(minimumRemovalsToBalanceArray.minRemoval(nums,k));
    }
}
