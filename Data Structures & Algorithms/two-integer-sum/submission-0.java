class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i;
        int j;
        int n = nums.length;
        //loop
        for(i=0; i<n; i++){
            for(j=i+1; j<n; j++){
                if(nums[i] + nums[j] == target && i!=j){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}
