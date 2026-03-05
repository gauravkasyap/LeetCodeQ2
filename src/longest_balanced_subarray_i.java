import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class longest_balanced_subarray_i {
    public int longestBalanced(int[] nums) {
            int result = 0;

            for (int i = 0; i < nums.length; i++) {
                Set<Integer> evenSet = new HashSet<>();
                Set<Integer> oddSet = new HashSet<>();

                for (int j = i; j < nums.length; j++) {
                    if (nums[j] % 2 == 0) {
                        evenSet.add(nums[j]);
                    } else {
                        oddSet.add(nums[j]);
                    }

                    if (evenSet.size() == oddSet.size()) {
                        result = Math.max(result, j - i + 1);
                    }
                }
            }
            return result;

    }
    public static void main(String[] args) {
     longest_balanced_subarray_i longestBalancedSubarrayI = new longest_balanced_subarray_i();
     int[] num ={3, 2, 2, 5, 4};
        System.out.println(longestBalancedSubarrayI.longestBalanced(num));
    }
}
