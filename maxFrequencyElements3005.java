import java.util.*;

class Solution3005 {
    public int maxFrequencyElements(int[] nums) {
        int ans=0;
int fmax=0;
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            if(freqMap.getOrDefault(num, 0)>fmax){
                fmax=freqMap.get(num);
                ans=fmax;

            }
            else if(freqMap.getOrDefault(num, 0)==fmax){
                ans+=freqMap.get(num);
            }
        }
        return ans;
    }
}


public class maxFrequencyElements3005 {
    public static void main(String[] args) {
        Solution3005 sol = new Solution3005();

        int[] nums = {1,2,3,4,5};
        int result = sol.maxFrequencyElements(nums);
        System.out.println(result);
    }
}
