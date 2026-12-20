class Solution {
    public int maxProduct(int[] nums) {
        int ans=nums[0];
        int max=nums[0],min=nums[0];

        for(int i=1;i<nums.length;i++){
            int temp=min;
            min=Math.min(nums[i]*min,Math.min(nums[i],nums[i]*max));
            max=Math.max(nums[i]*temp,Math.max(nums[i],nums[i]*max));

            ans=Math.max(ans,Math.max(min,max));
        }
        return ans;
    }
}