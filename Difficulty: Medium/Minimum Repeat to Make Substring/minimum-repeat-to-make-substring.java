class Solution {
    public int minRepeats(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();
        int lps[] = new int[m];
        int len = 0;
        int j = 1;
 while (j < m) {
            if (s2.charAt(j) == s2.charAt(len)) {
                len++;
                lps[j] = len;
                j++;
            }
            else {
                if (len != 0) {
                    len = lps[len - 1];
                }
                else {
                    lps[j] = 0;
                    j++;
                }
            }
        }

        int min = (m + n - 1) / n;
        int total = (min + 1) * n;

        int i = 0;
        j = 0;
        while (i < total) {

            char ch = s1.charAt(i % n);

            if (ch == s2.charAt(j)) {
                i++;
                j++;

                if (j == m) {
                    return (i + n - 1) / n;
                }
            }
            else {
                if (j != 0) {
                    j = lps[j - 1];
                }
                else {
                    i++;
                }
            }
        }

        return -1;
    }
}