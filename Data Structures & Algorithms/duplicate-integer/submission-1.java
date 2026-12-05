// import java.util.HashSet;

class Solution {
    public boolean hasDuplicate(int[] nums) {
        java.util.HashSet<Integer> set = new java.util.HashSet<Integer>();
        int n = nums.length;
        // loop
        for(int i=0; i<n; i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}



