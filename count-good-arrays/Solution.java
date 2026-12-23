import java.math.BigInteger;
import java.util.Arrays;

class Solution {
  static final ModInt MOD_INT = new ModInt(1_000_000_007);

  public int countGoodArrays(int[] nums) {
    int maxValue = Arrays.stream(nums).max().getAsInt();

    int[] dp = new int[maxValue + 1];
    for (int i = 1; i <= nums[0]; ++i) {
      dp[i] = 1;
    }

    for (int i = 1; i < nums.length; ++i) {
      int[] nextDp = new int[maxValue + 1];

      for (int prev = 0; prev <= maxValue; ++prev) {
        for (int d = -1; d <= 1; ++d) {
          int curr = prev + d;
          if (curr >= 1 && curr <= nums[i]) {
            nextDp[curr] = MOD_INT.addMod(nextDp[curr], dp[prev]);
          }
        }
      }

      dp = nextDp;
    }

    return Arrays.stream(dp).reduce(0, MOD_INT::addMod);
  }
}

class ModInt {
  int modulus;

  ModInt(int modulus) {
    this.modulus = modulus;
  }

  int mod(long x) {
    return Math.floorMod(x, modulus);
  }

  int modInv(int x) {
    return BigInteger.valueOf(x).modInverse(BigInteger.valueOf(modulus)).intValue();
  }

  int addMod(int x, int y) {
    return mod(x + y);
  }

  int multiplyMod(int x, int y) {
    return mod((long) x * y);
  }

  int divideMod(int x, int y) {
    return multiplyMod(x, modInv(y));
  }

  int powMod(int base, long exponent) {
    if (exponent == 0) {
      return 1;
    }

    return multiplyMod(
        (exponent % 2 == 0) ? 1 : base, powMod(multiplyMod(base, base), exponent / 2));
  }
}
