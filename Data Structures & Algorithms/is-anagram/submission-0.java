class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        // sorting
        Arrays.sort(a);
        Arrays.sort(b);
        // chaeck equality
        return Arrays.equals(a,b);

    }
}
