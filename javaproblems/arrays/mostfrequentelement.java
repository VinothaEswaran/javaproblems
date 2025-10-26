import java.util.*;
public class mostfrequentelement {
     public static void frequent(int arr[]){
        int max=0;
        int maxcount=arr[0];//same as 0;
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count > max){
                max=count;
                maxcount=arr[i];
            }
        }
         System.out.println(maxcount);
     }
       
    public static void main(String[] args) {
        int arr[]={1,2,1,1,1,3,3,3,3,3,3,3,3,3,3};
        frequent(arr);
    }
}
