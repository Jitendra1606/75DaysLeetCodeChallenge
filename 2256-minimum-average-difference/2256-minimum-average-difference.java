class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pre = new long[n];
        pre[0] = nums[0];

        for(int i = 1 ; i < n ; i++){
            pre[i] = pre[i - 1] + nums[i];
        }

        long[] suff = new long[n];
        suff[n - 1] = nums[n - 1];

        for(int i = n - 2 ; i >= 0 ; i--){
            suff[i] = suff[i + 1] + nums[i];
        }

        long min = Long.MAX_VALUE;
        long ans = 0;

        for(int i = 0 ; i < n ; i++){

            long leftavg = pre[i] / (i + 1);
            long rightavg = 0;

            if(i != n - 1){
                rightavg = suff[i + 1] / (n - i - 1);
            }

            long diff = Math.abs(leftavg - rightavg);

            if(diff < min){
                min = diff;
                ans = i;
            }
        }

        return (int)ans;
    }
}