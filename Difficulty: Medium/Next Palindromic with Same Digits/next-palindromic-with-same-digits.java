class Solution {
    public String nextPalin(String s) {
        int n = s.length();
        char[] v = s.toCharArray();
        int half = n / 2;

       
        int i = half - 2;
        while (i >= 0 && v[i] >= v[i + 1]) i--;
        if (i < 0) return "-1";  
        
        int j = half - 1;
        while (v[j] <= v[i]) j--;

        char t = v[i];
        v[i] = v[j];
        v[j] = t;
        reverse(v, i + 1, half - 1);
        for (int k = 0; k < half; k++) {
            v[n - 1 - k] = v[k];
        }
        return new String(v);
    }

    private void reverse(char[] arr, int l, int r) {
        while (l < r) {
            char t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
    }
}