public class partitioning_into_minimum_number_of_deci_binary_numbers {
    public int minPartitions(String n) {
        int count =0;
        for (int i =0; i<n.length();i++){
            if (count<(n.charAt(i)-'0')) count =(n.charAt(i)-'0');
        }
          return count;
    }
    public static void main(String[] args) {
        partitioning_into_minimum_number_of_deci_binary_numbers partitioningIntoMinimumNumberOfDeciBinaryNumbers =new partitioning_into_minimum_number_of_deci_binary_numbers();

        String s ="82734";
        System.out.println(partitioningIntoMinimumNumberOfDeciBinaryNumbers.minPartitions(s));
    }
}
