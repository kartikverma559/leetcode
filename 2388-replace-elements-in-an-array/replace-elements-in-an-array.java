class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mpp = new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            mpp.put(nums[i],i);
        }

        for(int i = 0; i < operations.length; i++) {

            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int index = mpp.get(oldVal);

            nums[index] = newVal;

            mpp.remove(oldVal);
            mpp.put(newVal, index);
        }
        return nums;
    }
}