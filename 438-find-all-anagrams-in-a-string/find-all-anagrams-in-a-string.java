class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int k=p.length();
        List<Integer> res =new ArrayList<>();
        int[] pc=new int[26];
        for(char c:p.toCharArray())
        pc[c-'a']++;
        for(int i=0;i<=n-k;i++){
            int[] sb=new int[26];
            for(int j=i;j<i+k;j++)
            sb[s.charAt(j)-'a']++;

            if(Arrays.equals(pc,sb))
            res.add(i);

        }
        return res;
    }
}