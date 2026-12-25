class Solution {
    HashSet<String> set;
    HashSet<String> seen;

    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("T");
        }

        set = new HashSet<>();
        seen = new HashSet<>();

        solve(sb, n, presses);
        return set.size();
    }

    public void solve(StringBuilder s, int n, int presses) {
        if (presses == 0) {
            set.add(s.toString());
            return;
        }

        String key = s.toString() + "," + presses;

        if (seen.contains(key))
            return;
        seen.add(key);

        for (int i = 1; i <= 4; i++) {
            StringBuilder sb = flipp(i, s, n);
            solve(sb, n, presses - 1);
        }
    }

    public StringBuilder flipp(int buttons, StringBuilder sb, int n) {
        StringBuilder s = new StringBuilder(sb);

        switch (buttons) {
            case 1:
                for (int i = 0; i < n; i++)
                    flip(s, i);
                break;

            case 2:
                for (int i = 1; i < n; i += 2)
                    flip(s, i);
                break;

            case 3:
                for (int i = 0; i < n; i += 2)
                    flip(s, i);
                break;

            case 4:
                for (int i = 0; i < n; i += 3)
                    flip(s, i);
                break;
        }

        return s;
    }

    public void flip(StringBuilder sb, int i) {
        sb.setCharAt(i, sb.charAt(i) == 'T' ? 'F' : 'T');
    }
}