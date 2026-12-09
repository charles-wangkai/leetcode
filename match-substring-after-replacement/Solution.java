import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Solution {
  public boolean matchReplacement(String s, String sub, char[][] mappings) {
    Set<Replacement> replacements =
        Arrays.stream(mappings)
            .map(mapping -> new Replacement(mapping[0], mapping[1]))
            .collect(Collectors.toSet());

    return IntStream.rangeClosed(0, s.length() - sub.length())
        .anyMatch(i ->
            IntStream.range(0, sub.length())
                .allMatch(j ->
                    sub.charAt(j) == s.charAt(i + j)
                        || replacements.contains(new Replacement(sub.charAt(j), s.charAt(i + j)))));
  }
}

record Replacement(char from, char to) {}
