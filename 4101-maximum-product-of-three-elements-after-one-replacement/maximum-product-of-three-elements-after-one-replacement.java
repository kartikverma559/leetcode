class Solution {
    public long maxProduct(int[] nums) {
        
        int[] arr = new int[nums.length];

        for(int i=0;i<nums.length;i++)
        {
            arr[i] = Math.abs(nums[i]);
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for(int x : arr)
        {
            if(x>first)
            {
                third = second;
                second = first;
                first = x;
            }

            else if(x>second)
            {
                third = second;
                second = x;
            }

            else if(x>third)
            {
                third = x;
            }
        }

        long prod = (long) first * second ;
        prod *= 100000L;
        return prod;
    }
}