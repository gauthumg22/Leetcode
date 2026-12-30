class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
        int l_max=height[l];
        int r_max=height[r];
        int w=0;

        while(l<r){
            if(l_max<r_max){
                l++;
                l_max=Math.max(l_max,height[l]);
                w+=l_max-height[l];
            }
            else{
                r--;
                r_max=Math.max(r_max,height[r]);
                w+=r_max-height[r];
            }
        }
        return w;
    }
}