public class binary_number_with_alternating_bits {
    public boolean hasAlternatingBits(int n) {
      StringBuilder string = new StringBuilder();
      while (n>0){
          string.append(n%2);
          n =n/2;
      }
      for (int i =0;i<string.length()-1; i++){
          if (string.charAt(i)==string.charAt(i+1)) return false;
      }
      return true;
    }

    public static void main(String[] args) {
          binary_number_with_alternating_bits binaryNumberWithAlternatingBits = new binary_number_with_alternating_bits();
          int n =11;

        System.out.println(binaryNumberWithAlternatingBits.hasAlternatingBits(n));
    }
}
