import java.util.HashMap;
import java.util.Map;

class Solution {
  public int countSubarrays(int[] nums) {
    Map<Integer, Integer> valueToCount = new HashMap<>();
    for (int value : nums) {
      valueToCount.put(value, valueToCount.getOrDefault(value, 0) + 1);
    }

    return valueToCount.values().stream().mapToInt(count -> count - 1).sum();
  }
}