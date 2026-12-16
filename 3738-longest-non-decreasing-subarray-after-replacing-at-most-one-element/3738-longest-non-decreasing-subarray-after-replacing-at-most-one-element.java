class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        
        // Dizi 1 veya 2 elemanlıysa, en fazla 1 değişiklikle tüm dizi azaltmayan yapılabilir
        if (n <= 2) {
            return n;
        }

        // 1. Adım: Soldan sağa giderek her indekste biten en uzun seriyi bul
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // 2. Adım: Sağdan sola giderek her indeksten başlayan en uzun seriyi bul
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // 3. Adım: En baştaki veya en sondaki elemanı değiştirme durumlarını başlangıç kabul et
        int maxLen = Math.max(1 + right[1], left[n - 2] + 1);

        // 4. Adım: Aradaki her bir i elemanını değiştirme senaryosunu kontrol et
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                // Sol ve sağ seriler ortadaki eleman değiştirilerek birleşebiliyor
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            } else {
                // Birleşemiyorsa sol veya sağ seriden uzun olanı 1 birim uzat
                maxLen = Math.max(maxLen, Math.max(left[i - 1], right[i + 1]) + 1);
            }
        }

        return maxLen;
    }
}