import java.util.Arrays;

public class special_positions_in_a_binary_matrix {
    public int numSpecial(int[][] mat) {
        int count=0;
         for (int i=0; i<mat.length; i++){
             int c=0;
             int r=0;
             for (int j =0; j<mat[0].length; j++){
                 if (mat[i][j]==1){
                     r++;
                     for (int k=0 ; k<mat.length ;k++){
                         if (mat[k][j]==1) c++;
                     }
                 }
             }
             if (c==1 && r==1) count++;
         }
       return count;
    }
    public static void main(String[] args) {
        special_positions_in_a_binary_matrix specialPositionsInABinaryMatrix =new special_positions_in_a_binary_matrix();
        int[][] mat={{0,0,0,0,0,1,0,0},{0,0,0,0,1,0,0,1},{0,0,0,0,1,0,0,0},{1,0,0,0,1,0,0,0},{0,0,1,1,0,0,0,0}};
        System.out.println(specialPositionsInABinaryMatrix.numSpecial(mat));
    }
}
