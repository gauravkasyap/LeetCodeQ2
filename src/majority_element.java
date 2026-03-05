import java.util.Arrays;

public class majority_element {
    public int majorityElement(int[] nums) {
        int majCount =0;
        int majNum=0;
        boolean[] check =new boolean[nums.length];
        for (int i=0; i<nums.length-1; i++){
            int count=0;
            int j=0;
            while (j<nums.length && !check[i]){
                if (nums[i]==nums[j]) {
                    count++;
                    check[i] = true;
                }
                j++;
            }
            if (majCount<count){
                majCount=count;
                majNum =nums[i];
            }
        }
        return majNum;

    }
    public static void main(String[] args) {
        majority_element majorityElement= new majority_element();
        int[] nums ={2,2,1,1,1,2,2};

        System.out.println(majorityElement.majorityElement(nums));

    }
}
