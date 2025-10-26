public class missingnuminarr {

    public static void missingnum(int arr[],int n){
        boolean present[]=new boolean[n];//{false,false,false,false,false}this is size 5
        for(int num:arr){
            if(num <= n){
               present[num-1]=true;//{true,true,false,true,false}
            }
        }
        for(int i=0;i<n;i++){
            if(!present[i]){
                System.out.print((i+1)+" ");
            }
        }
    }
    public static void main(String[] args) {
        int n=5;
        int arr[]={1,2,4};
        missingnum(arr,n);
    }
}
/* 
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        boolean[] present = new boolean[n+1];//size 5+1 =6 {f,f,f,f,f,f}

        for (int num : nums) {
            present[num] = true; //{t,t,f,t,f,f}
        }

        for (int i = 0; i <= n; i++) {
            if (!present[i]) {
                return i; 
            }
        }

        return -1; 
    }
}

    */