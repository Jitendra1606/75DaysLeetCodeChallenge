class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();

        int[] hash = new int[26];
        Arrays.fill(hash, -1);
        
        int[] pre = new int[n];
        for(int i = 0 ; i < n ; i++){
            int ind = s.charAt(i) - 'A';

            pre[i] = hash[ind];
            hash[ind] = i;
        }

        Arrays.fill(hash, n);

        int[] suff = new int[n];
        for(int i = n - 1 ; i >= 0 ; i--){
            int ind = s.charAt(i) - 'A';

            suff[i] = hash[ind];
            hash[ind] = i;
        }

        int ans = 0;

        for(int i = 0 ; i < n ; i++){
            ans += ((i - pre[i]) * (suff[i] - i));
        }

        return ans;
    }
}