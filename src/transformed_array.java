
import java.util.Arrays;

public class transformed_array {
    public int[] constructTransformedArray(int[] nums) {
      int[] result = new int[nums.length];
      int n = nums.length;

      for (int i=0; i< nums.length; i++){
         if (nums[i]>0) result[i] =nums[(i+nums[i])%n];
         else if (0>nums[i]) {
             result[i] =nums[((i+nums[i])%n+n)%n];
         }else {
              result[i]=nums[i];
         }
      }
      return result;
    }
    public static void main(String[] args) {
        transformed_array transformedArray = new transformed_array();

        int[] nums = {-1,4,-1};
        System.out.println(Arrays.toString(transformedArray.constructTransformedArray(nums)));
    }
}
