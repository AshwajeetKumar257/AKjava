public class spiral {
    //gfg.....

    //
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{6,6,5,4},{9,8,7,6},{4,6,3,1}};

        int fr=0;
        int lr=arr.length-1;
        int fc=0;
        int lc=arr[0].length-1;

        while(fr<lr && fc<lc){
            for(int i=fc;i<=lc;i++){
                System.out.print(arr[fr][i]+" ");
            }
            fr++;
            if(fr>lr || fc>lc){
                break;
            }
             for(int i=fr;i<=lr;i++){
                System.out.print(arr[i][lc]+" ");
            }
            lc--;
             if(fr>lr || fc>lc){
                break;
            }
             for(int i=lc;i>=fc;i--){
                System.out.print(arr[lr][i]+" ");
            }
            lr--;
             if(fr>lr || fc>lc){
                break;
            }
             for(int i=lr;i>=fr;i--){
                System.out.print(arr[i][fc]+" ");
            }
            fc++;
             if(fr>lr || fc>lc){
                break;
            }

        }
    }

}
