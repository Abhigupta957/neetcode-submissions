class Solution {
    public void reverseString(char[] s) {
        // length of string
        int n = s.length;

        // declaration
        int left = 0;
        int right = n-1;

        // condition
        while(left < right){
            // swapping
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}