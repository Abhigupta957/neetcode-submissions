class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // If s1 is longer than s2, it cannot fit inside s2
        if (n > m) return false;

        int[] count = new int[26];

        // Count how many times each character appears in s1
        for (int i = 0; i < n; i++) {
            count[s1.charAt(i) - 'a']++;
        }

        // Check each substring of s2 that has the same length as s1
        for (int i = 0; i < m; i++) {

            // Add the current character to our window
            count[s2.charAt(i) - 'a']--;

            // Once the window gets too big, remove its first character
            if (i >= n) {
                count[s2.charAt(i - n) - 'a']++;
            }

            // If all counts are zero, this window is a permutation of s1
            if (i >= n - 1 && isZero(count)) {
                return true;
            }
        }

        // No substring matched all the character counts
        return false;
    }

    private boolean isZero(int[] count) {
        // Every character must appear exactly as many times as it does in s1
        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }
}