class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int r;
        int z=0;
        int n=nums.length;
        for(r=0;r<n;r++){
            if(nums[r]==0) z++;
            if(z>k){
                if(nums[l]==0) z--;
                l++;
            }
        }
        return r-l;
        
    }
}