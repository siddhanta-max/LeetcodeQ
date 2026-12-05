class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int[] hash = new int[256];
        Arrays.fill(hash, -1);

        int n = s.length();
        int l = 0, r = 0, maxlen = 0;

        while(r < n)
        {
            char c = s.charAt(r);

            if (hash[c] != -1)
            {
                if (hash[c] >= l)
                {
                    l = hash[c] + 1;
                }
            }

            int len = r - l + 1;
            maxlen = Math.max(len, maxlen);

            hash[c] = r;
            r++;
        }
        return maxlen; 
    }
}