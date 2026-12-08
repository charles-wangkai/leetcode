class Solution {
  public int[] simulateArray(int[] nums, int k) {
    for (int i = 0; i < k; ++i) {
      nums = update(nums);
    }

    return nums;
  }

  int[] update(int[] nums) {
    int[] updated = nums.clone();
    for (int i = 0; i < updated.length; ++i) {
      if (i > 0 && nums[i] > nums[i - 1]) {
        ++updated[i];
      }
      if (i < nums.length - 1 && nums[i] <= nums[i + 1]) {
        --updated[i];
      }
    }

    return updated;
  }
}