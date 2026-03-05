public class count_binary_substrings {
    public int countBinarySubstrings(String s) {
        int res = 0, prev = 0, strk = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) strk++;
            else {
                prev = strk;
                strk = 1;
            }
            if (strk <= prev) res++;
        }
        return res;
    }
    public static void main(String[] args) {
        count_binary_substrings countBinarySubstrings =new count_binary_substrings();

        String s = "00110011";
        System.out.println(countBinarySubstrings.countBinarySubstrings(s));
    }
}
