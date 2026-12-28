import java.util.function.BinaryOperator;

class Solution {
  public long countSubarrays(int[] nums) {
    SparseTable andSparseTable = new SparseTable(nums, (x, y) -> x & y);
    SparseTable gcdSparseTable = new SparseTable(nums, this::gcd);

    long result = 0;
    for (int beginIndex = 0; beginIndex < nums.length; ++beginIndex) {
      int minIndex = beginIndex;
      while (minIndex < nums.length) {
        int and = andSparseTable.query(beginIndex, minIndex);
        int gcd = gcdSparseTable.query(beginIndex, minIndex);

        int maxIndex = -1;
        int lower = minIndex;
        int upper = nums.length - 1;
        while (lower <= upper) {
          int middle = (lower + upper) / 2;
          if (andSparseTable.query(beginIndex, middle) == and
              && gcdSparseTable.query(beginIndex, middle) == gcd) {
            maxIndex = middle;
            lower = middle + 1;
          } else {
            upper = middle - 1;
          }
        }

        if (and == gcd) {
          result += maxIndex - minIndex + 1;
        }

        minIndex = maxIndex + 1;
      }
    }

    return result;
  }

  int gcd(int x, int y) {
    return (y == 0) ? x : gcd(y, x % y);
  }
}

class SparseTable {
  int[][] st;
  BinaryOperator<Integer> operator;

  SparseTable(int[] values, BinaryOperator<Integer> operator) {
    st = new int[values.length][computeExponent(values.length) + 1];
    for (int i = 0; i < st.length; ++i) {
      st[i][0] = values[i];
    }
    for (int exponent = 1; exponent < st[0].length; ++exponent) {
      for (int i = 0; i + (1 << exponent) <= st.length; ++i) {
        st[i][exponent] =
            operator.apply(st[i][exponent - 1], st[i + (1 << (exponent - 1))][exponent - 1]);
      }
    }

    this.operator = operator;
  }

  int query(int beginIndex, int endIndex) {
    int exponent = computeExponent(endIndex - beginIndex + 1);

    return operator.apply(st[beginIndex][exponent], st[endIndex - (1 << exponent) + 1][exponent]);
  }

  private int computeExponent(int x) {
    return 31 - Integer.numberOfLeadingZeros(x);
  }
}
