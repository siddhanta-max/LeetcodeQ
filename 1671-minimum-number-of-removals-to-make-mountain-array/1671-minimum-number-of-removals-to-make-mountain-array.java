class Solution {
    public int minimumMountainRemovals(int[] nums) {
        
        int n = nums.length;

        int[] C = new int[n]; // C -> Climb array
        int[] D = new int[n]; // D -> Descent array

        Arrays.fill(C, 1);
        Arrays.fill(D, 1);

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < i; j++)
            {
                if (nums[j] < nums[i])
                {
                    C[i] = Math.max(C[i], C[j]+1) ;
                }
            }
        }

        for (int i = n-1; i >= 0; i--)
        {
            for (int j = n-1; j > i; j--)
            {
                if (nums[j] < nums[i])
                {
                    D[i] = Math.max(D[i], D[j]+1) ;
                }
            }
        }

        int best = 0;
        for (int i = 0; i < n; i++)
        {
            if (C[i] >= 2 && D[i] >= 2)
            {
                best = Math.max(best, C[i] + D[i] -1 );
            }
        }
        return n - best;
    }
}