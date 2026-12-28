class Solution {
  public int maxLevel(int x, int fastRate, int slowRate, int t) {
    while (true) {
      int required = (x < 70) ? fastRate : slowRate;
      if (x == 100 || required > t) {
        return x;
      }

      t -= required;
      ++x;
    }
  }
}