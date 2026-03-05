import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class anagram_groups {
    public List<List<String>> groupAnagrams(String[] strs) {
      List<List<String>> list = new ArrayList<>();
      boolean[] visited = new boolean[strs.length];
        for (int i =0; i<strs.length;i++) {
            if (visited[i]) continue;
            List<String> list1 = new ArrayList<>();
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            for (int j=0; j<strs.length; j++) {
                if (visited[j]) continue;
                char[] chars1 = strs[j].toCharArray();
                Arrays.sort(chars1);
                if (Arrays.equals(chars, chars1)) {
                    list1.add(strs[j]);
                    visited[j] =true;
                }
            }
            list.add(list1);
        }
      return list;
    }
    public static void main(String[] args) {
        anagram_groups anagramGroups = new anagram_groups();
        String[] str = {"act","pots","tops","cat","stop","hat"};

        System.out.println(anagramGroups.groupAnagrams(str));
    }
}
