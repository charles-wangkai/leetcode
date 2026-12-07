import java.util.Arrays;
import java.util.stream.Collectors;

class Solution {
  public String decryptMessage(String s) {
    return Arrays.stream(s.split(" "))
        .map(token -> {
          int index = token.indexOf('#');
          int key = Integer.parseInt(token.substring(index + 1));

          return token
              .substring(0, index)
              .chars()
              .mapToObj(c -> (char) (Math.floorMod(c - 'a' - key, 26) + 'a'))
              .map(String::valueOf)
              .collect(Collectors.joining());
        })
        .collect(Collectors.joining(" "));
  }
}