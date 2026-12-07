import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Key: Dizideki sayı, Value: O sayının indeksi
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Tamamlayıcı sayı daha önce eklendiyse indekslerini döndür
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            // Mevcut sayıyı ve indeksini kaydet
            map.put(nums[i], i);
        }

        return new int[] {};
    }
}