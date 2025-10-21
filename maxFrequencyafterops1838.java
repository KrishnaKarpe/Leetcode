// The frequency of an element is the number of times it occurs in an array.

// You are given an integer array nums and an integer k. In one operation, you can choose an index of nums and increment the element at that index by 1.

// Return the maximum possible frequency of an element after performing at most k operations.

import java.util.*;

class Solution1838 {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0, right = 0, total = 0, maxFreq = 0;

        while (right < nums.length) {
            total += nums[right];
            while (total + k < nums[right] * (right - left + 1)) {
                total -= nums[left];
                left++;
            }
            maxFreq = Math.max(maxFreq, right - left + 1);
            right++;
        }
        return maxFreq;
    }
}


public class maxFrequencyafterops1838 {
    public static void main(String[] args) {
        Solution1838 sol = new Solution1838();

        int[] nums = {1, 2, 3, 4, 5};
        int k = 100000;
        int result = sol.maxFrequency(nums, k);
        System.out.println(result);
    }
}
