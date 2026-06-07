import java.util.*;
public class print2darraycolomwise {
    public static void main(String[] args) {
        int arr[][]=new int[3][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        //.just swaping(i,j) se dikkat aajati h idex out of bound 
        for(int j=0;j<3;j++){
            for(int i=0;i<3;i++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }


    }
}
