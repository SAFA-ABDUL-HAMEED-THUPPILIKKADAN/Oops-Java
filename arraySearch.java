import java.util.*;

public class arraySearch {

    public static void main(StringFunctions[] args) {

        int flag=0;

        Scanner sc = new Scanner(System.in);

        int[] arr1 = {1, 2, 3, 4, 5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};

        int size=arr1.length;


        System.out.println("Enter the element to search");


        int ele = sc.nextInt();

        for (int i = 0; i<size;i++){
            if (arr1[i] == ele) 
            {
                flag=1;
                System.out.println("Element present");
                break;
            }
        }

        if(flag==0){
            System.out.println("Element not found");
        }





    }

        
    }
    

