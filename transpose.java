public class transpose {
    public static void main(String[] args) {
        int arr[][]={{2,3,4,5},{5,6,7,8},{0,9,8,7},{1,2,2,1}};

        System.out.println("before transpose..........");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();
        }
       
        System.out.println();
        for(int i=0;i<4;i++){
            for(int j=0;j<i;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        System.out.println("after transpose........");
       for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
       
        
        }
}
