import java.util.*;
public class row_max {
    public static void main(String[] args) {
        int arr[][]=new int[4][5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<4;i++){
            for(int j=0;j<5;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        
        int maxrow=0;
        int maxr=-1;
        for(int i=0;i<4;i++){
            int sumrow=0;
            for(int j=0;j<5;j++){
                sumrow+=arr[i][j];
            }
            //maxrow=sumrow;
            if(maxrow<sumrow){
                maxrow=sumrow;
                 maxr=i;
            }
        }
        System.out.println("maxrow="+maxr);
        System.out.println("max row sum is:"+maxrow);
        

    }
}
