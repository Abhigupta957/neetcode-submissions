class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] product = new int[nums.length];
        int prod = 1;
        for (int i=nums.length-1; i>=0; i--){
            product[i] = prod;
            prod *= nums[i];
        }

        prod = nums[0];
        for (int i=1; i<nums.length; i++){
            product[i] *= prod;
            prod *= nums[i];
        }

        return product;
        
    }
}  
