import java.util.Arrays;

// LeetCode 3983 - Subsequence After One Replacement | Time: O(N + M), Space: O(N)
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int INF = m + 1;
        
        // pref[i]: s'nin ilk i karakterinin t'de bittiği en küçük indeks
        int[] pref = new int[n + 1];
        Arrays.fill(pref, INF);
        pref[0] = -1;

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j < m) {
                pref[i + 1] = j++;
            } else {
                break;
            }
        }

        if (pref[n] < m) return true; // Değişiklik yapmadan zaten alt dizi

        // suff[i]: s'nin i..n-1 kısmının t'de başladığı en büyük indeks
        int[] suff = new int[n + 1];
        Arrays.fill(suff, -1);
        suff[n] = m;

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j >= 0) {
                suff[i] = j--;
            } else {
                break;
            }
        }

        // s[i] yerine joker koyduğumuzda arada t'den en az 1 karakter kalıyor mu?
        for (int i = 0; i < n; i++) {
            if (pref[i] != INF && suff[i + 1] != -1 && pref[i] + 1 < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }
}