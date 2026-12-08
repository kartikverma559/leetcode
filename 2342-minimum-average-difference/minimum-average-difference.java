class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pre = new long[n];
        long[] suff = new long[n];

        long sumP = 0;
        long sumS = 0;

        for(int i = 0; i < n; i++) {
            sumP += nums[i];
            pre[i] = sumP;

            sumS += nums[n-i-1];
            suff[n-i-1] = sumS;
        }

        int idx = 1;
        long min = Long.MAX_VALUE;
        int index = 0;

        for(int i = 0; i < n; i++) {
            long left = pre[i] / (i+1);
            long right = 0;

            if(idx < n) {
                right = suff[idx] / (n-idx);
                idx++;
            }

            long diff = Math.abs(left-right);

            if(diff < min) {
                min = diff;
                index = i;
            }
        }

        return index;
    }
}