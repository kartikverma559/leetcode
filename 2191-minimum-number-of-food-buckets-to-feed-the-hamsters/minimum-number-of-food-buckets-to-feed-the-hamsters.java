// class Solution {
//     public int minimumBuckets(String s) {
//         char[] arr = s.toCharArray();

//         int n = s.length();

//         if(n==1) 
//         {
//             if(arr[0]=='H') return -1;
//             else return 0;
//         }

//         int[] dp = new int[n];
//         Arrays.fill(dp,-1);

//         for(int i=0;i<n;i++)
//         {
//             if((i==0 && arr[i]=='H') && (arr[i+1]=='.'))
//             {
//                 dp[i+1]=1;
//             }

//             else if(i<=n-1 && arr[i]=='H')
//             {
//                 if(dp[i-1]==1)
//                 {
//                     continue;
//                 }
//                 else if((i+1)>=n)
//                 {
//                     if((dp[i-1]!=1) && (arr[i-1]=='.'))
//                     {
//                         dp[i-1]=1;
//                     }
//                 }
//                 else if((arr[i+1]=='.') && (arr[i-1]=='.'))
//                 {
//                     dp[i+1]=1;
//                 }
//             }
//         }

//         int cnt = 0;
//         for(int x : dp)
//         {
//             if(x==1) cnt++;
//         }

//         return cnt==0 ? -1 : cnt;

//     }
// }


class Solution {
    public int minimumBuckets(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        int cnt = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Already served by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    cnt++;
                }

                // Otherwise, place bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    cnt++;
                }

                // No adjacent empty position
                else {
                    return -1;
                }
            }
        }

        return cnt;
    }
}
