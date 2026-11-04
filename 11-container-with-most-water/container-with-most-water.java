class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int k = height.length - 1;
        int max = 0;

        while (i < k) {
            int x = Math.min(height[i], height[k]);
            int value = x * (k - i);

            if (value > max) {
                max = value;
            }

            if (height[i] > height[k]) {
                k--;
            } else {
                i++;
            }
        }

        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna