class Solution {
    public long maxProduct(int[] nums) {
        int largest = 0;
        int secondLargest = 0;

        for (int num : nums) {
            int val = Math.abs(num);

            if (val >= largest) {
                secondLargest = largest;
                largest = val;
            }
            else if (val > secondLargest) {
                secondLargest = val;
            }
        }

        return 100000L * largest * secondLargest;
    }
}