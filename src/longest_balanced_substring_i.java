import java.util.Arrays;

public class longest_balanced_substring_i {
    public int longestBalanced(String s) {
        int n = s.length();
        int[] cnt = new int[26];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            Arrays.fill(cnt, 0);
            int mx = 0, v = 0;
            for (int j = i; j < n; ++j) {
                int c = s.charAt(j) - 'a';
                if (++cnt[c] == 1) {
                    ++v;
                }
                mx = Math.max(mx, cnt[c]);
                if (mx * v == j - i + 1) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
       longest_balanced_substring_i longestBalancedSubarrayI =new longest_balanced_substring_i();
        String s="zzabccy";

        System.out.println(longestBalancedSubarrayI.longestBalanced(s));
    }
}
