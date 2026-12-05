class Solution {
    public String resultingString(String s) {
        Deque<Character> stk=new ArrayDeque<>();

        for(char c:s.toCharArray()){
            if(stk.isEmpty()) stk.offerFirst(c);
            else{
                if(Math.abs(stk.peekFirst()-c)==1 || Math.abs(stk.peekFirst()-c)==25){
                    stk.pollFirst();
                }
                else stk.offerFirst(c);
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!stk.isEmpty()){
            sb.append(stk.pollFirst());
        }
        sb.reverse();
        return sb.toString();
    }
}