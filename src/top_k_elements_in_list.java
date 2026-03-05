import java.util.*;

public class top_k_elements_in_list {
    //********************************this is only for logic building****************************
//    public int[] topKFrequent(int[] nums, int k) {
//            int[] result = new int[k];
//            boolean[] visit = new boolean[nums.length];
//            int[] freq = new int[nums.length];
//
//            for (int i=0; i<nums.length; i++){
//                if (visit[i]) continue;
//                int count =0;
//                for (int j =0; j<nums.length;j++){
//                    if(visit[j]) continue;
//                    if (nums[i]==nums[j]){
//                        count++;
//                        visit[j]=true;
//                    }
//                }
//                freq[i]=count;
//            }
//
//            for(int i=0;i<k ; i++){
//                int maxfreq =0;
//                int indx = -1;
//                for(int j =0; j<nums.length; j++){
//                    if(maxfreq<freq[j]){
//                        maxfreq =freq[j];
//                        indx =j;
//                    }
//                }
//                result[i] =nums[indx];
//                freq[indx] = 0;
//            }
//            return result;
//        }

    //***********************************Using Bucket short**********************
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums)
            map.put(n, map.getOrDefault(n, 0) + 1);

        List<Integer>[] bucket = new List[nums.length + 1];
        for (int key : map.keySet()) {
            int freq = map.get(key);
            if (bucket[freq] == null)
                bucket[freq] = new ArrayList<>();
                bucket[freq].add(key);
        }

        int[] res = new int[k];
        int idx = 0;

        for (int i = bucket.length - 1; i >= 0 && idx < k; i--) {
            if (bucket[i] != null) {
                for (int num : bucket[i]) {
                    res[idx++] = num;
                    if (idx == k) break;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        top_k_elements_in_list topKElementsInList = new  top_k_elements_in_list();
        int[] nums ={1,2,2,3,3,3};
        int k= 2;
        System.out.println(Arrays.toString(topKElementsInList.topKFrequent(nums, k)));
    }
}
