class Solution{
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[][] pre = new int[n][2];
        pre[0][0] = 1;

        int max = 1;

        for(int i = 1 ; i < n ; i++){
            int d = nums[i] - nums[i - 1];

            if(i > 1 && pre[i - 1][1] == d){
                pre[i][0] = pre[i - 1][0] + 1;
            }else{
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            max = Math.max(max, pre[i][0]);
        }

        if(max == n){
            return n;
        }

        max++;

        int[][] suff = new int[n][2];
        suff[n - 1][0] = 1;

        for(int i = n - 2 ; i >= 0 ; i--){
            int d = nums[i + 1] - nums[i];

            if(i < n - 2 && suff[i + 1][1] == d){
                suff[i][0] = suff[i + 1][0] + 1;
            }else{
                suff[i][0] = 2;
            }

            suff[i][1] = d;
        }

        for(int i = 1 ; i < n - 1 ; i++){
            int d = nums[i + 1] - nums[i - 1];

            if(d % 2 != 0) continue;

            int diff = d / 2;

            if(pre[i - 1][1] == diff){
                max = Math.max(max, 2 + pre[i - 1][0]);
            }

            if(suff[i + 1][1] == diff){
                max = Math.max(max, 2 + suff[i + 1][0]);
            }

            if(pre[i - 1][1] == d && suff[i + 1][1] == d){
                max = Math.max(max, pre[i - 1][0] + 1 + suff[i + 1][0]);
            }
        }

        return max;
    }
}

// class Solution {
//     public int longestArithmetic(int[] nums) {
//         int n = nums.length;

//         int[][] pre = new int[n][2];
//         pre[0][0] = 1;

//         int ans = 1;

//         for(int i = 1 ; i < n ; i++){
//             int diff = nums[i] - nums[i - 1]; //checking difference

//             if(i > 1 && pre[i - 1][1] == diff){
//                 pre[i][0] = pre[i - 1][0] + 1; //for length of subarray
//             }
//             else{
//                 pre[i][0] = 2; //default length for any 2 consecutive elements is 2
//             }

//             pre[i][1] = diff;
//             ans = Math.max(ans, pre[i][0]);
//         }

//         if(ans == n){ //if entire array is arithmetic, just return from here
//             return n;
//         }

//         //1 possibility - modify an element adjacent to our longest arithmetic subarray, always inc by 1
//         ans++; 

//         int[][] suff = new int[n][2];
//         suff[n - 1][0] = 1;

//         for(int i = n - 2 ; i >= 0 ; i--){
//             int diff = nums[i + 1] - nums[i];

//             if(i < n - 2 && suff[i + 1][1] == diff){
//                 suff[i][0] = suff[i + 1][0] + 1;
//             }
//             else{
//                 suff[i][0] = 2;
//             }

//             suff[i][1] = diff;
//         }

//         for(int i = 1 ; i < n - 1 ; i++){
//             int d = nums[i + 1] - nums[i - 1];

//             if(d % 2 != 0){
//                 continue;
//             }

//             int diff = d / 2;

//             //case 1 : append 2 elements to the left arithmetic subarray
//             if(pre[i - 1][1] == diff){
//                 ans = Math.max(ans, pre[i - 1][0] + 2);
//             }

//             //case 2 : append 2 elements to the right arithmetic subarray
//             if(suff[i + 1][1] == diff){
//                 ans = Math.max(ans, suff[i + 1][0] + 2);
//             }

//             //case 3 : connect the subarrays on both sides
//             if(pre[i - 1][1] == diff && suff[i + 1][1] == diff){
//                 ans = Math.max(ans, pre[i - 1][0] + 1 + suff[i + 1][0]);
//             }
//         }

//         return ans;
//     }
// }