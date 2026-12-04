
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int size = nums.length;
        int i = 0, j = 0;
        long p = 1;
        int mx = 0;

        while(j < size) {

            p = p * nums[j];

            while(i <= j && p >= k) {
                p = p / nums[i];
                i++;
            }

            mx += (j - i + 1);

            j++;
        }

        return mx;
    }
}
