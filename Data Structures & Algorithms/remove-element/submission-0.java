class Solution {
    public int removeElement(int[] nums, int val) {
        // length of nums
        int n = nums.length;
        // initialization
        int i = 0;
        // condition check
        while(i < n){
            if(nums[i] == val){
                nums[i] = nums[n-1];
                n = n-1;
            }else{
                i++;
            }
        }
        return n;
    }
}