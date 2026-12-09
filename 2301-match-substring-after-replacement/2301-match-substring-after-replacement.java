class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();

        HashMap<Character, Set<Character>> map = new HashMap<>();
        for (char[] p : mappings) {
            map.putIfAbsent(p[0], new HashSet<>());
            map.get(p[0]).add(p[1]);
        }

        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (s.charAt(i + j) != sub.charAt(j)
                        && (!map.containsKey(sub.charAt(j)) || !map.get(sub.charAt(j)).contains(s.charAt(i + j)))) {
                    break;
                }
                if (j == m - 1)
                    return true;
            }
        }

        return false;
    }
}