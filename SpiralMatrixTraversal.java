import java.util.*;
public class SpiralMatrixTraversal{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        int matrix[][]= new int[3][3];
        for(int i=0 ; i<3 ; i++){
            for(int j=0 ; j<3 ; j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        ArrayList<Integer>result = new ArrayList<>();
        int top=0;
        int bottom=2;
        int l=0;
        int r=2;
        while(top<=bottom && l<=r){
            for(int i=l ; i<=r ; i++){
                result.add(matrix[top][i]);
            }
            top++;
            for(int i=top ; i<=bottom ; i++ ){
                result.add(matrix[i][r]);
            }
            r--;
            if(top<=bottom){
                for(int i=r ; i>=l ; i--){
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(l<=r){
                for(int i=bottom ; i>=top ; i--){
                    result.add(matrix[i][l]);
                }
                l++;
            }
        }
        System.out.println(result);
    }
}
