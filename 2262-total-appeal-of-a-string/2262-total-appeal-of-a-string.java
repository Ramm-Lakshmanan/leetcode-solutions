class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long ans=0;
        int[] alph=new int[26];
        Arrays.fill(alph,-1);

        int[] nsc=new int[n];

        for(int i=n-1;i>=0;i--){
            int c=s.charAt(i)-'a';
            if(alph[c]==-1){
                nsc[i]=n;
            }
            else{
                nsc[i]=alph[c];
            }
            alph[c]=i;
        }
        
        for(int i=0;i<n;i++){
            long subarrays=((long)i+1L)*((long)nsc[i]-(long)i);
            ans+=subarrays;
        }
        return ans;
    }
}