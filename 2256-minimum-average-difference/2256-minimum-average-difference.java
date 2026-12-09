class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min=Long.MAX_VALUE;
        int idx=-1,n=nums.length;

        long[] pre=new long[n+2];

        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+(long)nums[i];
        }
        pre[n+1]=pre[n];

        for(int i=0;i<n;i++){
            long pavg=pre[i+1]/(long)(i+1);
            long savg=(i==n-1)?0:(pre[n+1]-pre[i+1])/(long)(n-i-1);
            if(Math.abs(pavg-savg)<min){
                min=Math.abs(pavg-savg);
                idx=i;
            }
        }

        return idx;
    }
}