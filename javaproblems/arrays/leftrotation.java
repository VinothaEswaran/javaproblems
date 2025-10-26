public class leftrotation {

    public static int[] leftrotate(int arr[],int k){
        int n=arr.length;
        int a=k%n;
        int res[]=new int[n];
        for(int i=0;i<n;i++){
            res[(i-a+n)%n]=arr[i];
        }
       return res;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int k=3;
        int res[]=leftrotate(arr,k);
        for(int num:res){
            System.out.print(num+" ");
        }
    }
}
