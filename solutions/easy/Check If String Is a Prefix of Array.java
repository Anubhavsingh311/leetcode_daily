// Title: Check If String Is a Prefix of Array
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(i) != word.charAt(j)) return false;
                i++;
            }

            if (i == s.length()) return true;
        }
        return false;
    }
}
