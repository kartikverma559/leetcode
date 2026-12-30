class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> mpp = new HashMap<>();

        
        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];

            mpp.put(s, mpp.getOrDefault(s, 0) + 1);
        }

        
        for (int i = 0; i < arr.length; i++) {

            if (mpp.get(arr[i]) == 1) {
                k--;

                if (k == 0) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}