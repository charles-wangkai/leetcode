class Solution {
  public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
    int n = positions.length;

    long[] leftDp = buildLeftDp(positions, revenue, gap);
    long[] rightDp = buildRightDp(positions, revenue, gap);

    long result = leftDp[leftDp.length - 1];
    int leftIndex = -1;
    int rightIndex = 0;
    for (int i = 0; i < n; ++i) {
      while (positions[i] - positions[leftIndex + 1] >= 2 * gap) {
        ++leftIndex;
      }
      while (rightIndex != n && positions[rightIndex] - positions[i] < 2 * gap) {
        ++rightIndex;
      }

      result =
          Math.max(
              result,
              (long) boost * revenue[i]
                  + ((leftIndex == -1) ? 0 : leftDp[leftIndex])
                  + ((rightIndex == n) ? 0 : rightDp[rightIndex]));
    }

    return result;
  }

  long[] buildLeftDp(int[] positions, int[] revenue, int gap) {
    long[] leftDp = new long[positions.length];
    int leftIndex = -1;
    for (int i = 0; i < leftDp.length; ++i) {
      while (positions[i] - positions[leftIndex + 1] >= gap) {
        ++leftIndex;
      }

      leftDp[i] =
          Math.max(
              (i == 0) ? 0 : leftDp[i - 1],
              revenue[i] + ((leftIndex == -1) ? 0 : leftDp[leftIndex]));
    }

    return leftDp;
  }

  long[] buildRightDp(int[] positions, int[] revenue, int gap) {
    long[] rightDp = new long[positions.length];
    int rightIndex = rightDp.length;
    for (int i = rightDp.length - 1; i >= 0; --i) {
      while (positions[rightIndex - 1] - positions[i] >= gap) {
        --rightIndex;
      }

      rightDp[i] =
          Math.max(
              (i == rightDp.length - 1) ? 0 : rightDp[i + 1],
              revenue[i] + ((rightIndex == rightDp.length) ? 0 : rightDp[rightIndex]));
    }

    return rightDp;
  }
}