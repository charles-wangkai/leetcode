import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

class Solution {
  public long findPermutationDifference(String s, String t) {
    Map<Character, List<Integer>> sLetterToIndices = buildLetterToIndices(s);
    Map<Character, List<Integer>> tLetterToIndices = buildLetterToIndices(t);

    return sLetterToIndices.keySet().stream()
        .mapToLong(letter -> {
          List<Integer> sIndices = sLetterToIndices.get(letter);
          List<Integer> tIndices = tLetterToIndices.get(letter);

          return IntStream.range(0, sIndices.size())
              .map(i -> Math.abs(sIndices.get(i) - tIndices.get(i)))
              .asLongStream()
              .sum();
        })
        .sum();
  }

  Map<Character, List<Integer>> buildLetterToIndices(String str) {
    Map<Character, List<Integer>> letterToIndices = new HashMap<>();
    for (int i = 0; i < str.length(); ++i) {
      letterToIndices.putIfAbsent(str.charAt(i), new ArrayList<>());
      letterToIndices.get(str.charAt(i)).add(i);
    }

    return letterToIndices;
  }
}