class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        Map<Integer,Integer> hm=new TreeMap<>();
        for(int i=0;i<n;i++) hm.put(nums[i],i);

        for(int[] op:operations){
            int idx=hm.get(op[0]);
            nums[idx]=op[1];
            hm.remove(op[0]);
            hm.put(op[1],idx);
        }
        return nums;
    }
}