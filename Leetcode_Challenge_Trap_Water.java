class Solution {
    public int trap(int[] height) {
        int i;
        int n = height.length;
        int total = 0;
        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];
        int[] minimum = new int[n];
        int[] result = new int[n];
        // Populate maxLeft array
        maxLeft[0] = 0; // No element to the left of the first element
        for (i = 1; i < n; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i - 1]);
        }

        // Populate maxRight array
        maxRight[n - 1] = 0; // No element to the right of the last element
        for (i = n - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], height[i + 1]);
        }

        for (i = 0; i < n; i++) {
            minimum[i] = Math.min(maxLeft[i], maxRight[i]);
            result[i] = minimum[i] - height[i];
            if (minimum[i] < height[i]) {
                result[i] = 0;
            }
            total = total + result[i];
        }
        return total;
    }

    // PSVM entry point
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int trappedWater = sol.trap(height);

        System.out.println("Trapped water: " + trappedWater);
    }
}

