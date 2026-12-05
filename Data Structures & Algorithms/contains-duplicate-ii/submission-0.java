class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        java.util.HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        // int i;
        // int m = i-lastIdx();
        for(int i=0; i<n; i++){
            if(map.containsKey(nums[i])){
                int lastIdx = map.get(nums[i]);
                if(i- lastIdx<=k){
                    return true;
                }
            }
            map.put(nums[i],i);
        }
        return false;
    }
}