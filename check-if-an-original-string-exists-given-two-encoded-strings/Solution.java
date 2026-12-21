import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

class Solution {
  public boolean possiblyEquals(String s1, String s2) {
    return check(new HashMap<>(), s1, 0, 0, s2, 0, 0);
  }

  boolean check(
      Map<State, Boolean> cache,
      String s1,
      int index1,
      int prefix1,
      String s2,
      int index2,
      int prefix2) {
    if (prefix1 > prefix2) {
      return check(cache, s2, index2, prefix2, s1, index1, prefix1);
    }
    if (prefix1 != 0) {
      return check(cache, s1, index1, 0, s2, index2, prefix2 - prefix1);
    }
    if (index1 == s1.length()) {
      return index2 == s2.length() && prefix2 == 0;
    }

    State state = new State(s1, index1, prefix1, s2, index2, prefix2);
    if (!cache.containsKey(state)) {
      cache.put(state, isMatch(cache, s1, index1, prefix1, s2, index2, prefix2));
    }

    return cache.get(state);
  }

  boolean isMatch(
      Map<State, Boolean> cache,
      String s1,
      int index1,
      int prefix1,
      String s2,
      int index2,
      int prefix2) {
    if (Character.isLetter(s1.charAt(index1))) {
      if (prefix2 != 0) {
        return check(cache, s1, index1 + 1, 0, s2, index2, prefix2 - 1);
      }
      if (index2 == s2.length()) {
        return false;
      }
      if (Character.isLetter(s2.charAt(index2))) {
        return (s1.charAt(index1) == s2.charAt(index2))
            && check(cache, s1, index1 + 1, 0, s2, index2 + 1, 0);
      }

      int nextIndex2 = findNextIndex(s2, index2);
      int[] lengths2 = buildLengths(s2, index2, nextIndex2);

      return Arrays.stream(lengths2)
          .anyMatch(length2 -> check(cache, s1, index1 + 1, 0, s2, nextIndex2, length2 - 1));
    }

    int nextIndex1 = findNextIndex(s1, index1);
    int[] lengths1 = buildLengths(s1, index1, nextIndex1);

    if (prefix2 != 0) {
      return Arrays.stream(lengths1)
          .anyMatch(length1 -> check(cache, s1, nextIndex1, length1, s2, index2, prefix2));
    }
    if (index2 == s2.length()) {
      return false;
    }
    if (Character.isLetter(s2.charAt(index2))) {
      return Arrays.stream(lengths1)
          .anyMatch(length1 -> check(cache, s1, nextIndex1, length1 - 1, s2, index2 + 1, 0));
    }

    int nextIndex2 = findNextIndex(s2, index2);
    int[] lengths2 = buildLengths(s2, index2, nextIndex2);

    for (int length1 : lengths1) {
      for (int length2 : lengths2) {
        if (check(cache, s1, nextIndex1, length1, s2, nextIndex2, length2)) {
          return true;
        }
      }
    }

    return false;
  }

  int findNextIndex(String s, int index) {
    while (index != s.length() && Character.isDigit(s.charAt(index))) {
      ++index;
    }

    return index;
  }

  int[] buildLengths(String s, int beginIndex, int endIndex) {
    int[] digits = IntStream.range(beginIndex, endIndex).map(i -> s.charAt(i) - '0').toArray();

    if (digits.length == 1) {
      return new int[] {digits[0]};
    }
    if (digits.length == 2) {
      return new int[] {digits[0] + digits[1], digits[0] * 10 + digits[1]};
    }

    return new int[] {
      digits[0] + digits[1] + digits[2],
      digits[0] * 10 + digits[1] + digits[2],
      digits[0] + digits[1] * 10 + digits[2],
      digits[0] * 100 + digits[1] * 10 + digits[2]
    };
  }
}

record State(String s1, int index1, int prefix1, String s2, int index2, int prefix2) {}
