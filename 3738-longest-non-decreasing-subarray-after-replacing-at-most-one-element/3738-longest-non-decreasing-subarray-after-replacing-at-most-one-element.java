class Solution{
    public int longestSubarray(int[] nums){
        int n = nums.length;

        if(n == 1) return 1;

        int[] pre = new int[n];
        pre[0] = 1;

        for(int i = 1 ; i < n ; i++){
            if(nums[i] >= nums[i - 1]){
                pre[i] = pre[i - 1] + 1;
            }else{
                pre[i] = 1;
            }
        }

        int[] suff = new int[n];
        suff[n - 1] = 1;

        for(int i = n - 2 ; i >= 0 ; i--){
            if(nums[i] <= nums[i + 1]){
                suff[i] = suff[i + 1] + 1;
            }else{
                suff[i] = 1;
            }
        }

        int max = 1;

        for(int i = 0 ; i < n ; i++){
            max = Math.max(max, pre[i]);
            max = Math.max(max, suff[i]);

            if(i == 0){
                max = Math.max(max, 1 + suff[i + 1]);
            }
            else if(i == n - 1){
                max = Math.max(max, 1 + pre[i - 1]);
            }
            else{
                max = Math.max(max, 1 + suff[i + 1]);
                max = Math.max(max, 1 + pre[i - 1]);

                if(nums[i - 1] <= nums[i + 1]){
                    max = Math.max(max, pre[i - 1] + 1 + suff[i + 1]);
                }
            }
        }

        return max;
    }
}

// class Solution {
//     public int longestSubarray(int[] nums) {
//         int n = nums.length;

//         if(n == 1) return 1;

//         int[] pre = new int[n];
//         pre[0] = 1;

//         for(int i = 1; i < n; i++){
//             if(nums[i] >= nums[i - 1]){
//                 pre[i] = pre[i - 1] + 1;
//             }else{
//                 pre[i] = 1;
//             }
//         }

//         int[] suff = new int[n];
//         suff[n - 1] = 1;

//         for(int i = n - 2; i >= 0; i--){
//             if(nums[i] <= nums[i + 1]){
//                 suff[i] = suff[i + 1] + 1;
//             }else{
//                 suff[i] = 1;
//             }
//         }

//         int max = 1;

//         for(int i = 0; i < n; i++){

//             max = Math.max(pre[i], max);
//             max = Math.max(suff[i], max);

//             if(i == 0){
//                 max = Math.max(max, suff[i + 1] + 1);
//             }
//             else if(i == n - 1){
//                 max = Math.max(max, pre[i - 1] + 1);
//             }
//             else{
//                 max = Math.max(max, pre[i - 1] + 1);
//                 max = Math.max(max, suff[i + 1] + 1);

//                 if(nums[i - 1] <= nums[i + 1]){
//                     max = Math.max(max,
//                         pre[i - 1] + 1 + suff[i + 1]);
//                 }
//             }
//         }

//         return max;
//     }
// }
