
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate consecutive differences
        long[] diff = new long[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        // Step 2: Calculate equal difference runs from left
        int[] left = new int[n - 1];

        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {

            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 3: Calculate equal difference runs from right
        int[] right = new int[n - 1];

        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {

            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 4: Find the longest original arithmetic subarray
        int maxLength = 2;

        for (int i = 0; i < n - 1; i++) {
            maxLength = Math.max(maxLength, left[i] + 1);
        }

        // One replacement can extend an existing sequence
        maxLength = Math.min(n, maxLength + 1);

        // Step 5: Try changing every middle element
        for (int i = 1; i < n - 1; i++) {

            long numerator = (long) nums[i + 1] - nums[i - 1];

            // Required difference must be an integer
            if (numerator % 2 != 0) {
                continue;
            }

            long d = numerator / 2;

            // Count elements extending towards left
            int leftLength = 1;

            if (i - 2 >= 0 && diff[i - 2] == d) {
                leftLength += left[i - 2];
            }

            // Count elements extending towards right
            int rightLength = 1;

            if (i + 1 < n - 1 && diff[i + 1] == d) {
                rightLength += right[i + 1];
            }

            // Left + replaced element + right
            int currentLength = leftLength + 1 + rightLength;

            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }
}
