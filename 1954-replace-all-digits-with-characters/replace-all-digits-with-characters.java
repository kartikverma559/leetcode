class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        if(s.length()%2==0)
        {
            for(int i=1;i<s.length();i+=2)
            {
                int digit = s.charAt(i)-'0';
                char ch = s.charAt(i-1);
                sb.setCharAt(i,shift(ch,digit));
            }
        }
        else
        {
            for(int i=1;i<s.length()-1;i+=2)
            {
                int digit = s.charAt(i)-'0';
                char ch = s.charAt(i-1);
                sb.setCharAt(i,shift(ch,digit));
            }
        }
        return sb.toString();
    }

    char shift(char ch,int digit)
    {
        return (char)(ch+digit);
    }
}