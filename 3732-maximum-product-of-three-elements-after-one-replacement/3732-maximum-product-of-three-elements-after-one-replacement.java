class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        
        long pos1=(long)nums[0]*(long)nums[1];
        long pos2=(long)nums[n-1]*(long)nums[n-2];
        long pos3=(long)nums[0]*(long)nums[n-1];


        return Math.max(pos1*100000L,Math.max(pos1*-100000L,Math.max(pos2*100000L,Math.max(pos2*-100000L,Math.max(pos3*100000L,pos3*-100000L)))));
    }
}