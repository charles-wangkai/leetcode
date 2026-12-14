import java.util.Arrays;

class Solution {
  public int longestGoodSubsequence(int[] nums) {
    boolean[] primes = buildPrimes(Arrays.stream(nums).max().getAsInt());

    int[] dp = new int[nums.length];
    for (int i = 0; i < dp.length; ++i) {
      dp[i] = 1;
      for (int j = 0; j < i; ++j) {
        if (primes[Math.abs(nums[i] - nums[j])]) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
    }

    return Arrays.stream(dp).max().getAsInt();
  }

  boolean[] buildPrimes(int limit) {
    boolean[] primes = new boolean[limit + 1];
    Arrays.fill(primes, true);
    primes[0] = false;
    primes[1] = false;

    for (int i = 2; i < primes.length; ++i) {
      if (primes[i]) {
        for (int j = i * 2; j < primes.length; j += i) {
          primes[j] = false;
        }
      }
    }

    return primes;
  }
}