import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class minimum_increment_to_make_array_unique {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int count =0;
        for (int i=1; i<nums.length;i++){
            if (nums[i]<=nums[i-1]){
                count += nums[i-1]-nums[i]+1;
                nums[i]=nums[i-1]+1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        minimum_increment_to_make_array_unique minimumIncrementToMakeArrayUnique = new minimum_increment_to_make_array_unique();
        int[] nums ={3,2,1,2,1,7};

        System.out.println(minimumIncrementToMakeArrayUnique.minIncrementForUnique(nums));

    }
}
