import java.util.Scanner;

public class Symmetric {
    public static void main(StringFunctions[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number no of row and coloumn:");
        int r=sc.nextInt();
        int flag=0;
        int m1[][]=new int[r][r];
        System.out.println("Enter matrix:");
        for(int i=0;i<r;i++){
            for(int j=0;j<r;j++){
                System.out.print("Enter element [" + (i+1) + "][" + (j+1) + "]: ");
                m1[i][j]=sc.nextInt();

            }
        }
           for(int i=0;i<r;i++){
            for(int j=0;j<r;j++){
                if(m1[i][j]!=m1[j][i]){
                    flag=1;
                    break;
                }
                if (flag==1)break;

            }
            
        }
        if(flag==1){
            System.out.println("Not symmetric");
        }
        else{
            System.out.println("Symmetric");
        }

    }
    
}
