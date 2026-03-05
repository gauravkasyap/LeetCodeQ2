import java.util.Arrays;

public class sort_integers_by_the_number_of_1_bits {
    public int[] sortByBits(int[] arr) {
        Integer[] temp = Arrays.stream(arr).boxed().toArray(Integer[]::new);

        Arrays.sort(temp, (a, b) -> {
            int countA = Integer.bitCount(a);
            int countB = Integer.bitCount(b);

            if (countA == countB) {
                return a - b;
            }
            return countA - countB;
        });

        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }

        return arr;
    }
    public static void main(String[] args) {
     sort_integers_by_the_number_of_1_bits sortIntegersByTheNumberOf1Bits = new sort_integers_by_the_number_of_1_bits();

     int[] arr = {0,1,2,3,4,5,6,7,8};

        System.out.println(Arrays.toString(sortIntegersByTheNumberOf1Bits.sortByBits(arr)));
    }
}
