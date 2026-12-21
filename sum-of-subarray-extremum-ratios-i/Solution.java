class Solution {
  public double extremumRatioSum(int[] nums) {
    double result = 0;
    for (int beginIndex = 0; beginIndex < nums.length; ++beginIndex) {
      int min = Integer.MAX_VALUE;
      int max = Integer.MIN_VALUE;
      for (int endIndex = beginIndex; endIndex < nums.length; ++endIndex) {
        min = Math.min(min, nums[endIndex]);
        max = Math.max(max, nums[endIndex]);

        result += (double) max / min;
      }
    }

    return result;
  }
}