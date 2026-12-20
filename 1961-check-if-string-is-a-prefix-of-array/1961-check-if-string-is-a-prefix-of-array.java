class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int len=0;
        for(String word:words){
            sb.append(word);
            len+=word.length();
            if(len==s.length()) return s.compareTo(sb.toString())==0;
        }
        return false;
    }
}