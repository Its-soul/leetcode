class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        
        boolean[][] valid = new boolean[256][256];

        for (int i = 0; i < mappings.length; i++) {
            char from = mappings[i][0];
            char to = mappings[i][1];

            valid[from][to] = true;
        }
        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if (a != b && !valid[b][a]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
}
