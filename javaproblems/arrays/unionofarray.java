import java.util.Scanner;

public class unionofarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int[] arr1=new int[n1];
        for(int i=0;i<n1;i++){
            arr1[i]=sc.nextInt();
        }
        int n2=sc.nextInt();
        int[] arr2=new int[n2];
        for(int i=0;i<n2;i++){
            arr2[i]=sc.nextInt();
        }
        int[] merge=new int[n1 + n2];
        for(int i=0;i<n1;i++){
            merge[i]=arr1[i];
        }
        for(int i=0;i<n2;i++){
            merge[n1 + i]=arr2[i];
        }
        for(int res:merge){
            System.out.print(res+" ");
        }
    }
}
//get user inputof array
//Set<Integer> res=new Set<>();
//for(int x:arr1){
//  res.add(x);
//}
//for(int x:arr2){
//  res.add(x);
//}
//System.out.println("Union:"+res);
// So the output wont display the repeated element example:arr1=1 2 3 4 5 and arr2=1 2 6 3 o/p:1 2 3 4 5 6
