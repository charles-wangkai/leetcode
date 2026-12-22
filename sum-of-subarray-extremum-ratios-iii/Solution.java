class Solution {
  public long extremumRatioSum(int[] nums) {
    long result = 0;
    int count = 0;
    for (int i = 0; i <= nums.length; ++i) {
      if (i != nums.length && i != 0 && nums[i] == nums[i - 1]) {
        ++count;
      } else {
        result += count * (count + 1L) / 2;
        count = 1;
      }
    }

    return result;
  }
}