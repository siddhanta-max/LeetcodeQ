class Solution {
    public  int[][] merge(int[][] intervals) {

        int n = intervals.length;

        Arrays.sort(intervals, (a,b) ->
        {
            if(a[0] != b[0])
            {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        List<int[]> ans = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            if(ans.isEmpty() || intervals[i][0] > ans.get(ans.size() - 1)[1])
            {
                ans.add(new int[]{intervals[i][0], intervals[i][1]});
            }
            else
            {
                int lastIndx = ans.size() - 1;
                int maxEnd = Math.max(ans.get(lastIndx)[1], intervals[i][1]);
                ans.get(lastIndx)[1] = maxEnd;
            }
        }
        return ans.toArray(new int[ans.size()][]);
        
    }
}