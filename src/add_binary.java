public class add_binary {
//    public String addBinary(String a, String b) {
//        StringBuilder string= new StringBuilder(" ");
//        long add =0;
//        long n = Math.max(a.length(), b.length());
//        for (long i =  (n-1); i>=0; i--){
//            if (a.charAt((int) i)=='1') add += (long) Math.pow(2,n-i-1);
//            if (b.length()>i && b.charAt((int) i)=='1') add +=(long) Math.pow(2,b.length()-i-1);
//        }
//        while (add>0){
//            string.append(add % 2);
//            add =add/2;
//        }
//        return string.reverse().toString();
//    }
    //**************************improved method*****************
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry == 1) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';

            sb.append(sum % 2);
            carry = sum / 2;
        }
        return sb.reverse().toString();
    }


    public static void main(String[] args) {
        add_binary addBinary = new add_binary();
        String a = "11";
        String b = "1";
        System.out.println(addBinary.addBinary(a,b));
    }
}
