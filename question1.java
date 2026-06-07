             //max ele nikalo each row se usme se jo minimum hoga usko batao
import  java.util.*;
public class question1 {
    public static void main(String[] args) {
       int arr[][]=new int[4][5];
       Scanner sc=  new Scanner(System.in);
       for(int i=0;i<4;i++){
            for(int j=0;j<5;j++){
                arr[i][j]=sc.nextInt();
            }
        }
       
        int  eachele[]=new int[4];
        for(int i=0;i<4;i++){
             int maxele=0;
            for(int j=0;j<5;j++){
                if(maxele<arr[i][j]){
                    maxele=arr[i][j];
                   

                }
            }
             eachele[i]=maxele;
        }
            int min=eachele[0];
        for(int i=0;i<4;i++){
                if(min>eachele[i]){
                        min=eachele[i];
                }
        }

        System.out.println("minimum element is:"+min);

    }
}
