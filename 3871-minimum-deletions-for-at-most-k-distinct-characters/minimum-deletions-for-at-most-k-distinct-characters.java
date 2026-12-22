class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mpp = new HashMap<>();

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            mpp.put(ch,mpp.getOrDefault(ch,0)+1);
        }

        int cntKey = mpp.size();
        int ans = 0;
        ArrayList<Integer> list = new ArrayList<>();

        if(cntKey<=k) return 0;
        else
        {
            for(Map.Entry<Character,Integer> entry : mpp.entrySet())
            {
                list.add(entry.getValue());
            }

            Collections.sort(list);
            int ld = cntKey-k;
            for(int i=0;i<ld;i++)
            {
                ans+=list.get(i);
            }

            return ans;
        }
        
    }
}