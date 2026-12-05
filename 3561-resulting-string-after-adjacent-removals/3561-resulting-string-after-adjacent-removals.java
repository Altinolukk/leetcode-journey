class Solution {
    public String resultingString(String s) {
        // Karakterleri yığın (stack) mantığıyla tutup düzenlemek için StringBuilder
        StringBuilder sb = new StringBuilder(); 
        
        for (char f : s.toCharArray()) {
            int len = sb.length();
            
            // Yığın boş değilse ve en sondaki karakter ile mevcut karakter ardışıksa ikisini de yok et
            if (len > 0 && abc(sb.charAt(len - 1), f)) {
                sb.deleteCharAt(len - 1);
            } else {
                // Ardışık değilse mevcut karakteri sona ekle
                sb.append(f);
            }
        }
        
        return sb.toString();
    }

    // İki karakterin dairesel alfabede ardışık olup olmadığını kontrol eder
    public boolean abc(char s1, char s2) { 
        int diff = Math.abs(s1 - s2);
        // Fark 1 ise normal ardışık (a-b), 25 ise dairesel ardışık (a-z)
        return diff == 1 || diff == 25;
    }
}