import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
  public long countPairs(int[] nums, int d) {
    int[] digitSums =
        Arrays.stream(nums).map(x -> String.valueOf(x).chars().map(c -> c - '0').sum()).toArray();

    long result = 0;
    Map<Integer, Integer> digitSumToCount = new HashMap<>();
    for (int i = 0; i < digitSums.length; ++i) {
      if (i >= d) {
        digitSumToCount.put(
            digitSums[i - d], digitSumToCount.getOrDefault(digitSums[i - d], 0) + 1);
      }

      result += digitSumToCount.getOrDefault(digitSums[i], 0);
    }

    return result;
  }
}