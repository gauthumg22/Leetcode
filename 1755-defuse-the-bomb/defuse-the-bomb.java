class Solution {
    public int[] decrypt(int[] code, int k) {
        
        int n =code.length;
        int[] s= new int[n];
        int sum=0;
        if(k==0) return s;
        if(k>0){
            for(int i=1;i<=k;i++)
            sum+=code[i%n];
            for(int j=0;j<n;j++){
                s[j]=sum;
                sum-=code[(j+1)%n];
                sum+=code[(j+1+k)%n];
            }
        }
        else{
           for(int j = -1; j >= k; j--)
            sum += code[(j + n) % n];
           for(int i = 0; i < n; i++) {
           s[i] = sum;
           sum -= code[(i + k + n) % n];
           sum += code[i];
         }
        }
       
            return s;
    }
   
}