
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int withoutChange = 0;
        int withChange = 0;

        for (int i = 0; i < n; i++) {
            char ch = t.charAt(i);

            // Match using the replacement if needed
            if (withChange < m && s.charAt(withChange) == ch) {
                withChange++;
            }

            // Use one replacement for the next character
            withChange = Math.max(withChange, withoutChange + 1);

            // Match without replacement
            if (withoutChange < m && s.charAt(withoutChange) == ch) {
                withoutChange++;
            }

            if (withChange >= m) {
                return true;
            }
        }

        return false;
    }
}
