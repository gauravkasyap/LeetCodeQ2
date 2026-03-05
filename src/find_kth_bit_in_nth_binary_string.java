public class find_kth_bit_in_nth_binary_string {
    public char findKthBit(int n, int k) {
       StringBuilder s = new StringBuilder();
       for (int i=1;i<=n;i++){
           if (i==1){
               s.append("0");
           }else {
               s.append("1"+invert(String.valueOf(s)));
           }
       }
       return s.charAt(k-1);
    }
    public String invert(String s){
        StringBuilder stringBuilder = new StringBuilder();
        for (int i =0; i<s.length(); i++){
            if (s.charAt(i)=='0') stringBuilder.append("1");
            else stringBuilder.append("0");
        }
        return stringBuilder.reverse().toString();
    }
    public static void main(String[] args) {
     find_kth_bit_in_nth_binary_string findKthBitInNthBinaryString = new find_kth_bit_in_nth_binary_string();
     int n =4;
     int k = 11;

        System.out.println(findKthBitInNthBinaryString.findKthBit(n,k));
    }
}
