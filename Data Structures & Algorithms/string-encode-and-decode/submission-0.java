//import java.util.*;

class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();

        for (String str : strs) {
            encoded.append(str.length())
                   .append("#")
                   .append(str);
        }

        return encoded.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < s.length()) {

            // Find the '#'
            int j = i;

            while (s.charAt(j) != '#') {
                j++;
            }

            // Get length of the string
            int length = Integer.parseInt(s.substring(i, j));

            // Actual string starts after '#'
            int start = j + 1;
            int end = start + length;

            result.add(s.substring(start, end));

            // Move to next encoded string
            i = end;
        }

        return result;
    }
}