
import java.util.*;

public class Matrix {

    public static void main(StringFunctions[] args) {

        Scanner sc = new Scanner((System.in));

        System.out.println("Enter the number of rows: ");

        int rows = sc.nextInt();

        System.out.println("Enter the number of columns: ");

        int cols = sc.nextInt();

        int matrix1[][]=new int[rows][cols];
        int matrix2[][]=new int[rows][cols];
         int sum[][]=new int[rows][cols];

        System.out.println("Enter the matrix1 elements: ");

        for (int i = 0; i<rows;i++) {
            for (int j=0;j<cols;j++) {
                System.out.println("Enter element of matrix 1 at: " + i + "-"+j);
                matrix1[i][j]=sc.nextInt();
            }

        

        }

         for (int i = 0; i<rows;i++) {
            for (int j=0;j<cols;j++) {
                System.out.println("Enter element of matrix 2 at: " + i + "-"+j);
                matrix2[i][j]=sc.nextInt();
            }

        
            
        }

        for (int i=0;i<rows;i++) {
            for (int j=0;j<cols;j++) {
                sum[i][j] = matrix1[i][j]+matrix2[i][j];
            }
        }




        System.out.println("Sum of the 2 matrices:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }


        
    }
    
}
