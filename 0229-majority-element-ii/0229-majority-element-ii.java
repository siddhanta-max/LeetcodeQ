class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        int n = nums.length;
        int mini = (n/3) + 1;
        List<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums)
        {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            if (count == mini)
            {
                ans.add(num);
            }
            if (ans.size() == 2) break;
        }
        return ans;
        
    }
}