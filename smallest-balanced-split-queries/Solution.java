import java.util.Arrays;

class Solution {
  public int[] balancedSplits(String s, String[] queries) {
    int n = s.length();

    int[][] prefixCounts = new int[26][n + 1];
    for (char c = 'a'; c <= 'z'; ++c) {
      for (int i = 1; i <= n; ++i) {
        prefixCounts[c - 'a'][i] = prefixCounts[c - 'a'][i - 1] + ((s.charAt(i - 1) == c) ? 1 : 0);
      }
    }

    return Arrays.stream(queries)
        .mapToInt(query -> {
          char minLetter = query.charAt(0);
          char maxLetter = query.charAt(1);

          int index = -1;
          int lower = 0;
          int upper = n - 2;
          while (lower <= upper) {
            int middle = (lower + upper) / 2;
            if (computeDistinctLetterNum(prefixCounts, minLetter, maxLetter, 0, middle)
                >= computeDistinctLetterNum(
                    prefixCounts, minLetter, maxLetter, middle + 1, n - 1)) {
              index = middle;
              upper = middle - 1;
            } else {
              lower = middle + 1;
            }
          }

          return (index != -1
                  && computeDistinctLetterNum(prefixCounts, minLetter, maxLetter, 0, index)
                      == computeDistinctLetterNum(
                          prefixCounts, minLetter, maxLetter, index + 1, n - 1))
              ? index
              : -1;
        })
        .toArray();
  }

  int computeDistinctLetterNum(
      int[][] prefixCounts, char minLetter, char maxLetter, int beginIndex, int endIndex) {
    int result = 0;
    for (char letter = minLetter; letter <= maxLetter; ++letter) {
      if (prefixCounts[letter - 'a'][endIndex + 1] != prefixCounts[letter - 'a'][beginIndex]) {
        ++result;
      }
    }

    return result;
  }
}