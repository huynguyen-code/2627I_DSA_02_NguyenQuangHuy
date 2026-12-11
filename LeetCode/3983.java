class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }
        int n = s.length(), m = t.length();
        int[] prefix = new int [n + 1];
        Arrays.fill(prefix, Integer.MAX_VALUE);
        prefix[0] = 0;
        int p1 = 0;
        for (int p2 = 0; p2 < m && p1 < n; p2++) {
            if (s.charAt(p1) == t.charAt(p2)) {
                p1++;
                prefix[p1] = p2 + 1;
            }
        }
        int[] suffix = new int [n + 1];
        Arrays.fill(suffix, -1);
        suffix[n] = m;
        int p3 = n - 1;
        for (int p4 = m - 1; p4 >= 0 && p3 >= 0; p4--) {
            if (s.charAt(p3) == t.charAt(p4)) {
                suffix[p3] = p4;
                p3--;
            }
        }
        for (int i = 0; i < n; i++) {
            if (prefix[i] < suffix[i+1]) {
                return true;
            }
        }
        return false;
    }
}