class Solution {
  public int candyDistribution(int numAdults, int numChildren) {
    ++numChildren;

    for (int time = 0; ; time += 5) {
      int adultTaken = Math.min(4, numAdults);
      numAdults -= adultTaken;

      int childrenTaken = Math.min(12 - adultTaken, numChildren);
      numChildren -= childrenTaken;

      if (numChildren == 0) {
        return time;
      }
    }
  }
}