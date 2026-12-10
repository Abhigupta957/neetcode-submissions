class Solution {
    public String minWindow(String s, String t) {

        //count how many times each character is present in t
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int left = 0;
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        // Total characters is still n
        int count = t.length();

        // Move right pointer string
        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // If character is needed, decrease count
            if (map.containsKey(ch)) {

                if (map.get(ch) > 0) {
                    count--;
                }

                map.put(ch, map.get(ch) - 1);
            }

            // found all the required characters
            while (count == 0) {

                // Check current window is smaller
                int currentLength = right - left + 1;

                if (currentLength < minLength) {
                    minLength = currentLength;
                    start = left;
                }

                // removing leftmost character
                char leftChar = s.charAt(left);

                if (map.containsKey(leftChar)) {

                    map.put(leftChar, map.get(leftChar) + 1);

                    if (map.get(leftChar) > 0) {
                        count++;
                    }
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}
