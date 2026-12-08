
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long lS = 0;
        long minDiff = Long.MAX_VALUE;
        int res = 0;

        for (int i = 0; i < nums.length; i++) {

            lS += nums[i];

            long leftAvg = lS/ (i + 1);

            long rs = totalSum - lS;

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = rs / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                res = i;
            }
        }
        return res;
    }
}
