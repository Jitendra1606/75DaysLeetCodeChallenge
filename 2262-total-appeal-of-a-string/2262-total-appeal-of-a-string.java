class Solution {
    public long appealSum(String s) {
        int n = s.length();

        long cnt = 0, ans = 0;

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (!map.containsKey(ch)) {
                cnt += (i + 1);
            } else {
                cnt += (i - map.get(ch));
            }

            ans += cnt;

            map.put(ch, i);
        }

        return ans;
    }
}

// class Solution {
//     public long appealSum(String s) {
//         int n = s.length();

//         long ans = 0;
//         long cnt = 0;

//         Map<Character, Integer> map = new HashMap<>();

//         for(int i = 0 ; i < n ; i++){
//             char ch = s.charAt(i);

//             if(!map.containsKey(ch)){
//                 cnt += (i + 1);
//             }
//             else{
//                 cnt += (i - map.get(ch));
//             }

//             ans += cnt;
//             map.put(ch, i);
//         }

//         return ans;
//     }
// }