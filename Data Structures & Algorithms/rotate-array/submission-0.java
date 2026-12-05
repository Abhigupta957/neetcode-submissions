class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        // modulo
        k = k%n;
        // make a new Array
        int ans[] = new int[n];
        int j=0;

        for(int i=n-k; i<n; i++){
            ans[j] = nums[i];
            j++;
        }

        for(int i=0; i<n-k; i++){
            ans[j] = nums[i];
            j++;
        }
        for(int i = 0; i < n; i++){
            nums[i] = ans[i];
        }
    }
}