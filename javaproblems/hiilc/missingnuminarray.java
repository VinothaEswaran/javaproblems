package hiilc;

public class missingnuminarray {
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
