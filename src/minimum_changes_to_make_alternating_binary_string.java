public class minimum_changes_to_make_alternating_binary_string {
    public int minOperations(String s) {
        int start0 = 0;
        int start1 = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                if (s.charAt(i) != '0') start0++;
                if (s.charAt(i) != '1') start1++;
            } else {
                if (s.charAt(i) != '1') start0++;
                if (s.charAt(i) != '0') start1++;
            }
        }

        return Math.min(start0, start1);
    }
    public static void main(String[] args) {
        minimum_changes_to_make_alternating_binary_string minimumChangesToMakeAlternatingBinaryString = new minimum_changes_to_make_alternating_binary_string();
        String s ="10010100";

        System.out.println(minimumChangesToMakeAlternatingBinaryString.minOperations(s));

    }
}
