class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        int maxM = (int) (Math.log(num) / Math.log(2)) + 1;
        
        for (int m = maxM; m >= 3; m--) 
        {
            long low = 2;
            long high = (long) Math.pow(num, 1.0 / (m - 1)) + 1;
            
            while (low <= high) 
            {
                long mid = low + (high - low) / 2;
                int cmp = compareGeometricSum(num, mid, m);
                
                if (cmp == 0) 
                {
                    return String.valueOf(mid);
                } else if (cmp < 0) 
                {
                    low = mid + 1; 
                } else 
                {
                    high = mid - 1; 
                }
            }
        }
        
        return String.valueOf(num - 1);
    }
    
   
    private int compareGeometricSum(long target, long b, int m) {
        long sum = 1;
        long term = 1;
        
        for (int i = 1; i < m; i++) 
        { 
            if (term > (target - sum) / b) 
            {
                return 1; 
            }
            term *= b;
            sum += term;
        }
        
        return Long.compare(sum, target);
    }
}