class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        Map<Integer, Integer> ngeMap = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) 
        {
            while (!st.isEmpty() && st.peek() <= nums2[i]) 
            {
                st.pop();
            }
            if (st.isEmpty()) 
            {
                ngeMap.put(nums2[i], -1);
            } 
            else 
            {
                ngeMap.put(nums2[i], st.peek());
            }
            st.push(nums2[i]);
        }

        int m = nums1.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; i++) 
        {
            ans[i] = ngeMap.get(nums1[i]);
        }

        return ans;
    }
}