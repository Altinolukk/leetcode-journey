class Solution {
    public boolean checkString(String s) {
        boolean bGorulduMu = false;

        for (char c : s.toCharArray()) {
            if (c == 'b') {
                bGorulduMu = true;
            } else if (bGorulduMu) { 
                // c == 'a' demektir ve daha önce 'b' görülmüştür
                return false;
            }
        }

        return true;
    }
}