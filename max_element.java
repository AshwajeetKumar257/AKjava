import java.util.*;
public class max_element {
public static void main(String[] args) {
    int arr[][]=new int[3][3];
    Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        int max=arr[0][0];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
              if(max<arr[i][j]){
                max=arr[i][j];
              }
            }
        }

        System.out.println("your maximum element is:"+max);
    }
}
