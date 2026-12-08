class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] prefix = new long[n];
        long[] suffix = new long[n];

        long sum = 0;

        // Prefix averages
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            prefix[i] = sum / (i + 1);
        }

        // Suffix averages
        sum = 0;
        for (int i = n-1; i>=0; i--) {
            sum += nums[i];
            suffix[i] = sum / (n - i);
        }

        long min = Long.MAX_VALUE;
        int result = 0;
        for (int i=0; i<n; i++) {

            long leftAvg = prefix[i];
            long rightAvg = (i == n-1) ? 0 : suffix[i+1];
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                result = i;
            }
        }
        return result;
    }
}
