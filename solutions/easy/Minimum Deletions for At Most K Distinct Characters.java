// Title: Minimum Deletions for At Most K Distinct Characters
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
