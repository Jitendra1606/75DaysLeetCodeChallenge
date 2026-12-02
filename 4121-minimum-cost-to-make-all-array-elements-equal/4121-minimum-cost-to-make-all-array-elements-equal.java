class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;

        for(int i = 1 ; i < n - 1 ; i++){

            long pre = 0;
            int j = i;

            while(j - 1 >= 0 && nums[j] == nums[j - 1]) j--;

            if(j == 0) pre = 0;
            else pre = (long)j * nums[j];

            while(i + 1 < n && nums[i] == nums[i + 1]) i++;

            long suff = (long)(n - i - 1) * nums[i];
            ans = Math.min(ans, pre + suff);
        }

        return ans;
    }
}