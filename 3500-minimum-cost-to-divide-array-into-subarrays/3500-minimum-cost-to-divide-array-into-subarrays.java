class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        long kc = (long) k * C[n];

        long[] M = new long[n + 1], B = new long[n + 1];
        int head = 0, tail = 1;
        M[0] = 0;
        B[0] = kc;

        long dp = 0;
        for (int i = 1; i <= n; i++) {
            long x = P[i];
            while (head + 1 < tail && M[head + 1] * x + B[head + 1] <= M[head] * x + B[head]) head++;
            dp = x * C[i] + M[head] * x + B[head];

            if (i < n) {
                long m = -C[i];
                long b = dp - (long) k * C[i] + kc;
                while (tail - head >= 2
                        && (b - B[tail - 2]) * (M[tail - 2] - M[tail - 1])
                           <= (B[tail - 1] - B[tail - 2]) * (M[tail - 2] - m)) {
                    tail--;
                }
                M[tail] = m;
                B[tail] = b;
                tail++;
            }
        }
        return dp;
    }
}