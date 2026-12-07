import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> mpp = new HashMap<>();
        mpp.put(0, 1);
        int sum = 0;
        int ans = 0;
        
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int question = sum - k;
            
            ans += mpp.getOrDefault(question, 0);
            mpp.put(sum, mpp.getOrDefault(sum, 0) + 1);
        }
        
        return ans;
    }
}
