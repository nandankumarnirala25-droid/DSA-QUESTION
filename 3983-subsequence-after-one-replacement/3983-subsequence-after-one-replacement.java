class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // prefEnd[i] = smallest index in t matching s[0..i-1], or m if impossible
        int[] prefEnd = new int[n + 1];
        prefEnd[0] = -1;
        int ti = 0;
        for (int i = 1; i <= n; i++) {
            char target = s.charAt(i - 1);
            while (ti < m && t.charAt(ti) != target) {
                ti++;
            }
            if (ti < m) {
                prefEnd[i] = ti;
                ti++;
            } else {
                prefEnd[i] = m;
            }
        }

        // Already a subsequence without any replacement
        if (prefEnd[n] < m) {
            return true;
        }

        // suffStart[i] = largest index in t matching s[i..n-1], or -1 if impossible
        int[] suffStart = new int[n + 1];
        suffStart[n] = m;
        int tj = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char target = s.charAt(i);
            while (tj >= 0 && t.charAt(tj) != target) {
                tj--;
            }
            if (tj >= 0) {
                suffStart[i] = tj;
                tj--;
            } else {
                suffStart[i] = -1;
            }
        }

        // Try replacing s[i] with a character that matches some index in t strictly between left and right
        for (int i = 0; i < n; i++) {
            int left = prefEnd[i];
            int right = suffStart[i + 1];
            if (left < m && right >= 0 && right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}