class Solution {
    public int majorityElement(int[] nums) {
        // size of nums
        int n = nums.length;
        // using for loop
        for(int i=0; i<n; i++){
            int count = 0;     // for counting 

            for(int j=0; j<n; j++){
                // condition
                if(nums[i] == nums[j]){
                    count++;
                }
            }
            if(count > n/2){
                return nums[i];
            }
        }
        return -1;
    }
}