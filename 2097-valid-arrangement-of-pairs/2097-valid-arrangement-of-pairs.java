class Solution {
    private int[] keys, ids;
    private int k, shift, mask;

    private int id(int key) {
        int h = (key * 0x9E3779B9) >>> shift;
        while (true) {
            int kk = keys[h];
            if (kk == key) return ids[h];
            if (kk == -1) {
                keys[h] = key;
                ids[h] = k;
                return k++;
            }
            h = (h + 1) & mask;
        }
    }

    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        int cap = 4;
        while (cap < 4 * m) cap <<= 1;
        shift = 32 - Integer.numberOfTrailingZeros(cap);
        mask = cap - 1;
        keys = new int[cap];
        Arrays.fill(keys, -1);
        ids = new int[cap];

        int[] from = new int[m], to = new int[m];
        for (int i = 0; i < m; i++) {
            from[i] = id(pairs[i][0]);
            to[i] = id(pairs[i][1]);
        }

        int[] start = new int[k + 1], inDeg = new int[k];
        for (int i = 0; i < m; i++) {
            start[from[i] + 1]++;
            inDeg[to[i]]++;
        }
        for (int u = 0; u < k; u++) start[u + 1] += start[u];

        int[] adj = new int[m];
        int[] ptr = Arrays.copyOf(start, k);
        for (int i = 0; i < m; i++) adj[ptr[from[i]]++] = i;
        System.arraycopy(start, 0, ptr, 0, k);

        int s = from[0];
        for (int u = 0; u < k; u++) {
            if (start[u + 1] - start[u] - inDeg[u] == 1) {
                s = u;
                break;
            }
        }

        int[] stN = new int[m + 1], stE = new int[m + 1];
        int sp = 1, idx = m;
        stN[0] = s;
        stE[0] = -1;
        int[][] res = new int[m][];

        while (sp > 0) {
            int u = stN[sp - 1];
            if (ptr[u] < start[u + 1]) {
                int e = adj[ptr[u]++];
                stN[sp] = to[e];
                stE[sp] = e;
                sp++;
            } else {
                sp--;
                int e = stE[sp];
                if (e >= 0) res[--idx] = pairs[e];
            }
        }
        return res;
    }
}