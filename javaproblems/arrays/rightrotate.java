public class rightrotate {

    public static int[] rightrotate(int arr[],int k){
        int n=arr.length;
        int a=k%n;
        int res[]=new int[n];
        for(int i=0;i<n;i++){
            res[(i+a)%n]=arr[i];
        }
        return res;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int k=3;
        int res[]=rightrotate(arr,k);
        for(int num:res){
            System.out.print(num+" ");
        }
    }
}
