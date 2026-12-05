public class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();

        for (String str : strs) {
            result.append(str.length()).append("#").append(str);
        }

        return result.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < s.length()) {
            int j = i;

            // Find separator '#'
            while (s.charAt(j) != '#') {
                j++;
            }

            // Get length of the original string
            int length = Integer.parseInt(s.substring(i, j));

            // Extract original string
            String str = s.substring(j + 1, j + 1 + length);
            result.add(str);

            // Move to beginning of the next encoded string
            i = j + 1 + length;
        }

        return result;
    }
}
