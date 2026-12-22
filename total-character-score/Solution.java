import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

class Solution {
  public int calculateScore(String word, String chars, int[] limits) {
    Map<Character, Integer> letterToCount = new HashMap<>();
    for (char letter : word.toCharArray()) {
      letterToCount.put(letter, letterToCount.getOrDefault(letter, 0) + 1);
    }

    return IntStream.range(0, chars.length())
        .map(i -> Math.min(limits[i], letterToCount.getOrDefault(chars.charAt(i), 0)))
        .sum();
  }
}