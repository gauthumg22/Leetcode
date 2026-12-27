class Solution {
    public int[] decrypt(int[] code, int k) {
        
        int n =code.length;
        int[] s= new int[n];
        if(k==0) return s;
        for(int i=0;i<n;i++){
           int sum=0;

           if(k>0){
            for(int j=i+1;j<=k+i;j++)
                sum+=code[j%n];
            s[i]=sum;           
            }
            else {
                for(int j=i-1;j>=i+k;j--)
                sum+=code[(j+n)%n];
            s[i]=sum;
            }
        }
            return s;
    }
   
}