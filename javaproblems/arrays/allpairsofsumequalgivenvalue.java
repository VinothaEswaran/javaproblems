import java.util.*;
public class allpairsofsumequalgivenvalue {

    public static List<List<Integer>> pairssum(int arr[],int n){
            List<List<Integer>> result=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
              if(arr[i]+arr[j]==n){
                    result.add(Arrays.asList(arr[i],arr[j]));//aslist is used to indicate fixed size 
              }
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=7;
        List<List<Integer>> pairs=pairssum(arr,n);
        for(List<Integer> pair:pairs){{//why just list<Integer>bcoz loops takes one pair for 1st iteration
              System.out.print(pair);
        }
        }
    }
}
