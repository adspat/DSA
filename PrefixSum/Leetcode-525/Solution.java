import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int zero = 0;
        int one = 0;
        int ans = 0;
        Map<Integer, Integer> mpp = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                zero++;
            } else {
                one++;
            }

            int diff = zero - one;
            if (diff == 0) {
                ans = Math.max(ans, i + 1);
                continue;
            }
            
            if (!mpp.containsKey(diff)) {
                mpp.put(diff, i);
            } else {
                int index = mpp.get(diff);
                ans = Math.max(ans, i - index);
            }
        }
        return ans;
    }
}
