
// You are given an integer array nums and an integer k.

// You are allowed to perform the following operation on each element of the array at most once:

// Add an integer in the range [-k, k] to the element.
// Return the maximum possible number of distinct elements in nums after performing the operations.

import java.util.*;
class Solution12 {
    public int maxDistinctElements(int[] nums, int k) {
        
        if(nums.length<=(2*k)+1)return nums.length;

        Arrays.sort(nums);

        Long current = Long.MIN_VALUE;
        int ans=0;


        for(int num : nums){
            long target = Math.max(current +1, num-k);

            if(target <=num +k){
                ans++;
                current = target;
            }
            else{
            current = Math.max(current, num);
            }
        }
       return ans;
    }
}

public class maxDistinctElements {
    public static void main(String[] args) {
        Solution12 sol = new Solution12();

    int[] nums = {1, 2, 2, 3, 4};
    int k = 2;
    int result = sol.maxDistinctElements(nums, k);
    System.out.println(result);
    }

}
