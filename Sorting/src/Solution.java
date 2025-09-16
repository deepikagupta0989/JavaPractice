class Solution {
    public int majorityElement(int[] nums) {
      int count = 0;
        int candidate = nums[0];

        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            if (count == 0) {
                candidate = n;
            }

            if (n == candidate) {
                count++;
            } else {
                count--;
            }
        }
  return candidate;


    }
}