class Solution{
    public int longestGoodSubsequence(int[] nums){
        return (nums.length + 1) / 2;
    }
}


// class Solution {
//     public int longestGoodSubsequence(int[] nums) {
//         int n = nums.length;
//         int[] dp = new int[n];

//         int max = 1;

//         for(int i = 0 ; i < n ; i++){
//             dp[i] = 1;

//             for(int j = 0 ; j < n ; j++){
//                 if(isprime(i - j)){
//                     dp[i] = Math.max(dp[i], dp[j] + 1);
//                 }
//             }

//             max = Math.max(max, dp[i]);
//         }

//         return max;
//     }

//     public boolean isprime(int x){
//         if(x < 2) return false;

//         for(int i = 2 ; i * i <= x ; i++){
//             if(x % i == 0) return false;
//         }

//         return true;
//     }
// }