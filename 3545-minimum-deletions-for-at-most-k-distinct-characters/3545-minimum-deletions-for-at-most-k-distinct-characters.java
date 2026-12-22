class Solution {
    public int minDeletion(String s, int k) {
        int[] alph=new int[26];
        for(int i=0;i<s.length();i++){
            alph[s.charAt(i)-'a']++;
        }
        Arrays.sort(alph);

        int ans=0;
        for(int i=25;i>=0;i--){
            if(k>0) k--;
            else ans+=alph[i];
        }

        return ans;
    }
}