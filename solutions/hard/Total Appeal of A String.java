// Title: Total Appeal of A String
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/total-appeal-of-a-string/

        long ans = 0;
        for (int c = 0; c < 26; c++) {
            long gap = n - last[c] - 1;
            bad[c] += gap * (gap + 1) / 2;
            ans += total - bad[c];
        }
        return ans;
    }
}
