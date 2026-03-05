public class concatenation_of_consecutive_binary_numbers {
    public int concatenatedBinary(int n) {
        long result = 0;
        long MOD = 1000000007;
        StringBuilder add = new StringBuilder();
        StringBuilder s = new StringBuilder();
        for (int i=1;i<=n;i++){
            int j =i;
            while (j>0){
                add.append(j%2);
                j= j/2;
            }
            add.reverse();
            s.append(add);
            add.delete(0,add.length());
        }
       for (int i =0; i<s.length(); i++){
           result = (result*2+(s.charAt(i)-'0'))%MOD;
       }
       return (int) result;
    }
    public static void main(String[] args) {
    concatenation_of_consecutive_binary_numbers concatenationOfConsecutiveBinaryNumbers =new concatenation_of_consecutive_binary_numbers();

    int n = 5;
        System.out.println(concatenationOfConsecutiveBinaryNumbers.concatenatedBinary(n));
    }
}
