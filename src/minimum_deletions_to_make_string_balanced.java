import java.util.Stack;

public class minimum_deletions_to_make_string_balanced {
    public int minimumDeletions(String s) {
        int count =0;
        Stack<String> stack = new Stack<>();
        for (int i=0; i<s.length()-1;i++){

        }
       return count;
    }
    public static void main(String[] args) {
      minimum_deletions_to_make_string_balanced minimumDeletionsToMakeStringBalanced =new minimum_deletions_to_make_string_balanced();
      String s ="bbaaaaabb";
        System.out.println(minimumDeletionsToMakeStringBalanced.minimumDeletions(s));
    }
}
