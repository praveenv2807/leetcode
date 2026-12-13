
import java.util.*;

class Solution {
    public int longestGoodSubsequence(int[] nums) {

        int[] zanurevilo = nums;

        int max = 0;
        for (int num : zanurevilo) {
            max = Math.max(max, num);
        }

        boolean[] prime = new boolean[max + 1];
        Arrays.fill(prime, true);

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i * i <= max; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= max; j += i) {
                    prime[j] = false;
                }
            }
        }

        Map<Integer, Integer> dp = new HashMap<>();
        int maxLength = 1;

        for (int num : zanurevilo) {
            int best = 1;

            for (Map.Entry<Integer, Integer> entry : dp.entrySet()) {
                int diff = Math.abs(num - entry.getKey());

                if (prime[diff]) {
                    best = Math.max(best, entry.getValue() + 1);
                }
            }

            dp.put(num, Math.max(dp.getOrDefault(num, 0), best));

            maxLength = Math.max(maxLength, best);
        }

        return maxLength;
    }
}