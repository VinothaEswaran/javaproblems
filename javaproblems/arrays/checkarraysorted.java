public class checkarraysorted {

    public static boolean sorted(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        boolean res=sorted(arr);
        System.out.print(res);
    }
}
