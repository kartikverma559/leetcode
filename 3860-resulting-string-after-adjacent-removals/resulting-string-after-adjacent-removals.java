class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i=0;i<s.length();i++)
        {
            char ch1 = s.charAt(i);

            if(!st.isEmpty() && (Math.abs((st.peek()-'0')-(ch1-'0')))==1)
            {
                st.pop();
            }
            else if(!st.isEmpty() && (Math.abs((st.peek()-'0')-(ch1-'0')))==25) st.pop();

            else st.add(ch1);
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}