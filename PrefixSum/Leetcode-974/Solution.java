import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> mpp = new HashMap<>();
        int sum = 0;
        int ans = 0;
        mpp.put(0, 1);
        
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int question = ((sum % k) + k) % k;
            
            ans += mpp.getOrDefault(question, 0);
            mpp.put(question, mpp.getOrDefault(question, 0) + 1);
        }
        
        return ans;
    }
}
