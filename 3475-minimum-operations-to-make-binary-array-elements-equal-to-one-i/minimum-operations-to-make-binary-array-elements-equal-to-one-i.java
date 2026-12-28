class Solution {
    public int minOperations(int[] nums) {
        int n=nums.length;
        int k=3;
        int c=0;
        for(int i=0;i<=n-k;i++){
            if(nums[i]==0){
                c++;
                for(int j=i;j<k+i;j++){
                    if(nums[j]==1) nums[j]=0;
                    else nums[j]=1;
                }
            }
        
        }
          if(nums[n-1]==0||nums[n-2]==0||nums[n-3]==0) return -1;
          return c;
    } 
}