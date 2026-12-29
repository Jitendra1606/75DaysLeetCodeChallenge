class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int ans = x;

        while(t >= 0){
            if(ans < 70 && t >= fastRate){
                ans++;

                t -= fastRate;
            }
            else if(ans >= 70 && t >= slowRate){
                ans++;

                t -= slowRate;
            }
            else if(ans >= 100){
                return 100;
            }
            else{
                return ans;
            }
        }

        return ans;
    }
}