class Solution {
    public String resultingString(String s) {
        char[] a = s.toCharArray();
        int top = 0;
        for (char c : a) {
            if (top > 0) {
                int d = c - a[top - 1];
                if (d == 1 || d == -1 || d == 25 || d == -25) {
                    top--;
                    continue;
                }
            }
            a[top++] = c;
        }
        return new String(a, 0, top);
    }
}