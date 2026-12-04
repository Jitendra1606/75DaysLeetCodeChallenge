class Solution {
    public int firstMatchingIndex(String s) {
        char[] a = s.toCharArray();
        int n = s.length(), min = Integer.MAX_VALUE;
        for(int i = 0 ; i <= n / 2 ; i++){
            if(a[i] == a[n - i - 1]){
                min = Math.min(min, i);
            }
        }
        if(min == Integer.MAX_VALUE){
            return -1;
        }
        return min;
    }
}