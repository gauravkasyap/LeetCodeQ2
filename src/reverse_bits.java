public class reverse_bits {
//    public int reverseBits(int n) {
//        StringBuilder str = new StringBuilder();
//       int ans =0;
//        while (n>0){
//            str.append(n%2);
//            n=n/2;
//        }
//       str.reverse();
//        int i =0;
//        while (str.length()>0 && str.length()>i){
//            if (str.charAt(i)=='1') ans += (int) Math.pow(2,i);
//            i++;
//        }
//        return ans;
//
//    }
    //*******************improve version****************
public int reverseBits(int n) {

    int result = 0;

    for (int i = 0; i < 32; i++) {
        result <<= 1;         // shift left
        result |= (n & 1);    // take last bit of n
        n >>= 1;              // remove last bit from n
    }

    return result;
}

    public static void main(String[] args) {
        reverse_bits reverseBits = new reverse_bits();
         int n = 43261596;
        System.out.println(reverseBits.reverseBits(n));

    }
}
