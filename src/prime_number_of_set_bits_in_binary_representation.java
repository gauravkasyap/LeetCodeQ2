public class prime_number_of_set_bits_in_binary_representation {
    public int countPrimeSetBits(int left, int right) {
    int count = 0;
    for (int i =left; i<=right; i++){
        int bit = Integer.bitCount(i);
        if (isPrime(bit)){
            count++;
        }
    }

    return count;
    }
    public boolean isPrime(int n) {
        if (n<=1) {
            return false;
        }
        for (int i=2;i*i <= n;i++) {
            if (n%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        prime_number_of_set_bits_in_binary_representation primeNumberOfSetBitsInBinaryRepresentation = new prime_number_of_set_bits_in_binary_representation();

        int left = 6;
        int right = 10;
        System.out.println(primeNumberOfSetBitsInBinaryRepresentation.countPrimeSetBits(left,right));

    }
}
