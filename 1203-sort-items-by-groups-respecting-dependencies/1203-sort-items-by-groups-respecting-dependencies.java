class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int G = m;
        int[] gid = new int[n];
        for (int i = 0; i < n; i++) gid[i] = group[i] == -1 ? G++ : group[i];

        int E = 0;
        int[] istart = new int[n + 1], gstart = new int[G + 1];
        int[] iin = new int[n], gin = new int[G], gsz = new int[G];

        for (int i = 0; i < n; i++) {
            gsz[gid[i]]++;
            List<Integer> bl = beforeItems.get(i);
            E += bl.size();
            iin[i] = bl.size();
            for (int b : bl) {
                istart[b + 1]++;
                if (gid[b] != gid[i]) {
                    gstart[gid[b] + 1]++;
                    gin[gid[i]]++;
                }
            }
        }
        for (int i = 0; i < n; i++) istart[i + 1] += istart[i];
        for (int g = 0; g < G; g++) gstart[g + 1] += gstart[g];

        int[] ito = new int[E], gto = new int[gstart[G]];
        int[] ip = Arrays.copyOf(istart, n), gp = Arrays.copyOf(gstart, G);
        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                ito[ip[b]++] = i;
                if (gid[b] != gid[i]) gto[gp[gid[b]]++] = gid[i];
            }
        }

        int[] iq = new int[n];
        int qh = 0, qt = 0;
        for (int i = 0; i < n; i++) if (iin[i] == 0) iq[qt++] = i;
        while (qh < qt) {
            int u = iq[qh++];
            for (int e = istart[u]; e < istart[u + 1]; e++) {
                int v = ito[e];
                if (--iin[v] == 0) iq[qt++] = v;
            }
        }
        if (qt < n) return new int[0];

        int[] gq = new int[G];
        qh = 0;
        qt = 0;
        for (int g = 0; g < G; g++) if (gin[g] == 0) gq[qt++] = g;
        while (qh < qt) {
            int u = gq[qh++];
            for (int e = gstart[u]; e < gstart[u + 1]; e++) {
                int v = gto[e];
                if (--gin[v] == 0) gq[qt++] = v;
            }
        }
        if (qt < G) return new int[0];

        int[] off = new int[G];
        int run = 0;
        for (int t = 0; t < G; t++) {
            int g = gq[t];
            off[g] = run;
            run += gsz[g];
        }

        int[] res = new int[n];
        for (int t = 0; t < n; t++) {
            int u = iq[t];
            res[off[gid[u]]++] = u;
        }
        return res;
    }
}