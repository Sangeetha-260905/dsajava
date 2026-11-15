
class Solution {
    public int numOfSubarrays(int[] arr) {

        int mod = 1000000007;

        int odd = 0;
        int even = 1;

        int prefix = 0;
        int count = 0;

        for (int num : arr) {

            prefix += num;

            if (prefix % 2 == 0) {
                count += odd;
                even++;
            } 
            else {
                count += even;
                odd++;
            }

            count %= mod;
        }

        return count;
    }
}
