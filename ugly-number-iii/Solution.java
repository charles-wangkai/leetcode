class Solution {
  public int nthUglyNumber(int n, int a, int b, int c) {
    int result = -1;
    int lower = 1;
    int upper = 2_000_000_000;
    while (lower <= upper) {
      int middle = lower + (upper - lower) / 2;
      if (computeUglyNum(a, b, c, middle) >= n) {
        result = middle;
        upper = middle - 1;
      } else {
        lower = middle + 1;
      }
    }

    return result;
  }

  int computeUglyNum(int a, int b, int c, int limit) {
    return limit / a
        + limit / b
        + limit / c
        - (int) (limit / lcm(a, b))
        - (int) (limit / lcm(b, c))
        - (int) (limit / lcm(c, a))
        + (int) (limit / lcm(lcm(a, b), c));
  }

  long gcd(long x, long y) {
    return (y == 0) ? x : gcd(y, x % y);
  }

  long lcm(long x, long y) {
    return x / gcd(x, y) * y;
  }
}
