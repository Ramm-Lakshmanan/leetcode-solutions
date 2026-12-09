class Solution {
    public boolean matchReplacement(String s, String sub, char[][] m) {
        int n=s.length();
        Map<Character,HashSet<Character>> hm=new HashMap<>();
        for(char[] ele:m){
            if(hm.containsKey(ele[0])){
                hm.get(ele[0]).add(ele[1]);
            }
            else{
                hm.put(ele[0],new HashSet<>());
                hm.get(ele[0]).add(ele[1]);
            }
        }
        
        for(int i=0;i<n;i++){
            int k=i;
            boolean flag=true;
            for(int j=0;j<sub.length();j++){
                if(k<n && (sub.charAt(j)==s.charAt(k) || (hm.containsKey(sub.charAt(j)) && hm.get(sub.charAt(j)).contains(s.charAt(k))))){
                    k++;
                }
                else{
                    flag=false;
                    break;
                }
            }
            if(flag) return true;
        }
        return false;
    }
}