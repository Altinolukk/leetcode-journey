// LeetCode 3732 - Maximum Product of Three Elements After One Replacement | Time: O(N), Space: O(1)
class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0; // Mutlak değeri en büyük 1. sayı
        long max2 = 0; // Mutlak değeri en büyük 2. sayı

        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal > max1) {
                max2 = max1;
                max1 = absVal;
            } else if (absVal > max2) {
                max2 = absVal;
            }
        }

        // 3. elemanı +100.000 veya -100.000 seçerek çarpımı her zaman pozitif yaparız
        return max1 * max2 * 100_000L;
    }
}