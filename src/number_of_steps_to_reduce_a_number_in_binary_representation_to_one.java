public class number_of_steps_to_reduce_a_number_in_binary_representation_to_one {
    public int numSteps(String s) {
        int steps = 0, carry = 0;
        for (int i = s.length() - 1; i > 0; i--) {
            if ((s.charAt(i) & 1) + carry == 1) {
                steps += 2;
                carry = 1;
            } else
                steps += 1;
        }

        return steps + carry;
    }
    public static void main(String[] args) {
        number_of_steps_to_reduce_a_number_in_binary_representation_to_one numberOfStepsToReduceANumberInBinaryRepresentationToOne= new number_of_steps_to_reduce_a_number_in_binary_representation_to_one();
        String string ="1101";

        System.out.println(numberOfStepsToReduceANumberInBinaryRepresentationToOne.numSteps(string));
    }
}
