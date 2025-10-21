
import java.util.*;

class Solution3346 {
    public int maxFrequency(int[] nums, int k, int numOperations) {
       

        int maxVal = Arrays.stream(nums).max().getAsInt()+k+2;

        int[] freq = new int[maxVal];

        for(int num : nums){
            freq[num]++;
        }
        int maxFreq = 0;


        for(int i=1; i<maxVal; i++)freq[i] += freq[i-1];

        for(int t=0; t<maxVal; t++){
            int left=Math.max(0, t-k);
            int right=Math.min(k+t, maxVal - 1);

            int total = freq[right] - (left>0 ? freq[left-1] : 0);
            int freqq= freq[t]- (t>0 ? freq[t-1] : 0);


            maxFreq = Math.max(maxFreq,Math.min(numOperations, total-freqq) + freqq);
        }
       

        return maxFreq;
    }
}


public class maxFrequencyafterops {
    public static void main(String[] args) {
        Solution3346 sol = new Solution3346();

        int[] nums = {7,11,13,20};
        int k = 5;
        int numOperations = 4;
        int result = sol.maxFrequency(nums, k, numOperations);
        System.out.println(result);
    }
}
