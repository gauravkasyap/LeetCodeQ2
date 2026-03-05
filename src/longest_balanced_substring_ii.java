import java.util.Arrays;

public class longest_balanced_substring_ii {
//    public int longestBalanced(String s) {
//        int[] cunt = new int[3];
//        int reult=0;
//        for (int i=0; i<s.length(); i++){
//            Arrays.fill(cunt,0);
//            int max =0,v=0;
//            for (int j=i; j<s.length();j++){
//                int c =s.charAt(j)-'a';
//                if (++cunt[c]==1) ++v;
//                max = Math.max(max,cunt[c]);
//                if (max*v==j-i+1) reult = Math.max(reult,j-i+1);
//            }
//        }
//        return reult;
//    }
    //****************************Optimized code*************************
    public int longestBalanced(String s) {
        int n = s.length();
        int result = 0;

        for (int targetDistinct = 1; targetDistinct <= 3; targetDistinct++) {

            int[] count = new int[3];
            int left = 0, distinct = 0, maxFreq = 0;

            for (int right = 0; right < n; right++) {

                int c = s.charAt(right) - 'a';

                if (count[c]++ == 0)
                    distinct++;

                maxFreq = Math.max(maxFreq, count[c]);

                while (distinct > targetDistinct) {
                    int lc = s.charAt(left) - 'a';
                    if (--count[lc] == 0)
                        distinct--;
                    left++;
                }

                int windowLen = right - left + 1;

                if (distinct == targetDistinct &&
                        maxFreq * distinct == windowLen) {
                    result = Math.max(result, windowLen);
                }
            }
        }

        return result;
    }
    public static void main(String[] args) {
        longest_balanced_substring_ii longestBalancedSubstringIi = new longest_balanced_substring_ii();

        String s = "aabcc";

        System.out.println(longestBalancedSubstringIi.longestBalanced(s));
    }
}
