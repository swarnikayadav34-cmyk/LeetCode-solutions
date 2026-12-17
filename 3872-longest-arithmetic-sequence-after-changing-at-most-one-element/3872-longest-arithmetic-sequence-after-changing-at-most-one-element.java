class Solution {

    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int ans = 2;

        int[] diff = new int[n - 1];

       
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        int[] right = new int[n - 1];
        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        
        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, left[i] + 1);
        }

      
        for (int i = 0; i < n; i++) {

            
            if (i == 0) {
                ans = Math.max(ans, right[1] + 2);
                continue;
            }

          
            if (i == n - 1) {
                ans = Math.max(ans, left[n - 3] + 2);
                continue;
            }

            
            if (i >= 2) {
                ans = Math.max(ans,
                    calculate(nums, diff, left, right, i, diff[i - 2]));
            }

             if (i + 2 < n) {
                ans = Math.max(ans,
                    calculate(nums, diff, left, right, i, diff[i + 1]));
            }

            
            int gap = nums[i + 1] - nums[i - 1];

            if (gap % 2 == 0) {
                int d = gap / 2;

                ans = Math.max(ans,
                    calculate(nums, diff, left, right, i, d));
            }
        }

        return ans;
    }

private int calculate(
        int[] nums,
        int[] diff,
        int[] left,
        int[] right,
        int i,
        int d) {

   
    int L = 1;
    int R = 1;

 
    if (i >= 2 && diff[i - 2] == d) {
        L = left[i - 2] + 1;
    }

   
    if (i + 2 < nums.length && diff[i + 1] == d) {
        R = right[i + 1] + 1;
    }

  
    if (nums[i + 1] - nums[i - 1] == 2 * d) {
        return L + R + 1;
    }

   
    return Math.max(L, R) + 1;
  }
}
