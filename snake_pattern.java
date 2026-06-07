import java.util.*;
public class snake_pattern {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
            int arr[][]={{1,2,3,4},{3,4,5,6},{6,7,9,0}};
                //snake print rowsss wise
        //     for(int i=0;i<3;i++){
        //         if(i%2==0){
        //               for(int j=0;j<4;j++){
        //         System.out.print(arr[i][j]+" ");
        //               }
        //     }
        //     else{
        //           for(int j=arr.length;j>=0;j--){
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     }
        //     System.out.println();

        
        // }
       //snake print colom wise.......................
       for(int j=0;j<4;j++){
            if(j%2==0){
                for(int i=0;i<3;i++){
                System.out.print(arr[i][j]+" ");
            }
            }
            else{
                   for(int i=arr.length-1;i>=0;i--){
                System.out.print(arr[i][j]+" ");
            }
            }
            System.out.println();
            
        }
       

    }
}
