import java.util.Arrays;
import java.util.stream.IntStream;

class Solution {
  public int[] rearrangeArray(int[] nums, long k) {
    Arrays.sort(nums);

    if (Arrays.stream(nums).asLongStream().sum() == k
        || (Arrays.stream(nums).asLongStream().sum() > k
            && nums[0] == nums[nums.length - 1]
            && k % nums[0] == 0)) {
      return new int[0];
    }

    long prefixSum = 0;
    for (int i = 0; i < nums.length; ++i) {
      prefixSum += nums[i];
      if (prefixSum == k) {
        if (nums[i] != nums[nums.length - 1]) {
          int temp = nums[i];
          nums[i] = nums[nums.length - 1];
          nums[nums.length - 1] = temp;

          return nums;
        }

        return IntStream.concat(
                IntStream.range(1, nums.length).map(j -> nums[j]), IntStream.of(nums[0]))
            .toArray();
      }
    }

    return nums;
  }
}