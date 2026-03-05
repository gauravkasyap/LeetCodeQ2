import java.util.ArrayList;
import java.util.List;

public class binary_watch {
    public List<String> readBinaryWatch(int turnedOn){
        List<String> result =new ArrayList<>();
        for (int h =0; h<12;h++){
            for (int m =0; m<60;m++){
                int totalBit = Integer.bitCount(h)+Integer.bitCount(m);

                if (totalBit==turnedOn){
                    String s = h+":"+(m<10?"0"+m:m);
                    result.add(s);
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {
      binary_watch binaryWatch= new binary_watch();

      int To = 1;
        System.out.println(binaryWatch.readBinaryWatch(To));
    }
}
