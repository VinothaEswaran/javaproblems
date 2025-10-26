package hiilc;
import java.util.ArrayList;
import java.util.Arrays;

public class arrayleaders{

    public static ArrayList<Integer> leaders(int arr[]){
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int j;
            for(j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    break;
                }
            }
            if(j==arr.length){
                ans.add(arr[i]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={16,17,5,6,3};
        ArrayList<Integer> ans=leaders(arr);
       for(int res:ans){
        System.out.print(res+" ");
       }
    }
}
