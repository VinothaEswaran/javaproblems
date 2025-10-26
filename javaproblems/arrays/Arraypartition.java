import java.util.Arrays;

public class Arraypartition {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);//1,2,3,4
        int sum=0;
        for(int i=0;i<nums.length;i+=2){//nums[0],nums[2],nums[4]
            sum+=nums[i];//1+3=4
        }
        return sum;
    }
}

//output:4