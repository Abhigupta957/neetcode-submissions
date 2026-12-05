class Solution {
    public boolean isPalindrome(String s) {

        //  first string
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        //  initialize 
        int left = 0;
        int right = s.length() - 1;

        // check palindrome or not
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}