import java.util.Scanner;
public class removeduplicates {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){//current element
            boolean isduplicate=false;
            for(int j=0;j<i;j++){//j=0 no j value,no run of inner loop and its just print
                //check prev element of eg: j=0,1....for i=2 if same then skip otherwise prints.
                if(arr[i]==arr[j]){
                   isduplicate=true;
                   break;//skip
                }
        }
        if(!isduplicate){
            System.out.print(arr[i]+" ");
        }
    }
}
}
