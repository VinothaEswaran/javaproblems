import java.util.HashSet;
import java.util.Scanner;
public class commonelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }//Set is used to remove duplicates
        HashSet<Integer> res=new HashSet<>();//in method we call in main as Set<Integer> res=methodname(arr); and the datatype of mathod is Set<Integer>.
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                 res.add(arr[i]);
                }
            }
        }
        for(int num:res){
            System.out.print(num+" ");
        }
    }
}
