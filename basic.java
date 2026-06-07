import java.util.*;
public class basic {
    public static void main(String[] args) {
        int brr[][]=new int[2][3];
        int arr[][]={{1,2,3},{34,55,66},{11,22,33}};
        System.out.println(arr.length+" "+arr[0].length);//row colom
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

                                      // //taking input//
        // Scanner sc=new Scanner(System.in);
        // for(int i=0;i<2;i++){
        //     for(int j=0;j<3;j++){
        //         brr[i][j]=sc.nextInt();
        //     }
        // }
        // System.out.println("printing your 2darray");
        // for(int i=0;i<2;i++){
        //     for(int j=0;j<3;j++){
        //         System.out.print(brr[i][j]+" ");
        //     }
        //     System.out.println();
        // }

                            //sum of all element//

        int sum=0;
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
               sum+=arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
