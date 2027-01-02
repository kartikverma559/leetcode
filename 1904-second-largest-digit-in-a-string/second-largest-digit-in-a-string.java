class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                if (digit > a) {
                    b = a;
                    a = digit;
                } else if (digit < a && digit > b) {
                    b = digit;
                }
            }
        }

        return b;
    }
}