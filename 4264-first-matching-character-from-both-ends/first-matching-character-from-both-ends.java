class Solution {
    public int firstMatchingIndex(String s) {
        int min = Integer.MAX_VALUE;

        int left = 0;
        int right = s.length()-1;

        while(left<=right)
        {
            char ch1 = s.charAt(left);
            char ch2 = s.charAt(right);

            if(ch1==ch2)
            {
                min= Math.min(min,left);
            }

            left++;
            right--;
        }
        return min==Integer.MAX_VALUE ? -1 : min;
    }
}