// Title: Sum of Digits of String After Convert
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/sum-of-digits-of-string-after-convert/

        }
        
        
        String ns = sb.toString();
            sb.append((c - 'a' + 1));
        for (char c : s.toCharArray()) {
        StringBuilder sb = new StringBuilder();
    public int getLucky(String s, int k) {
class Solution {
        for (int i = 0; i < k; i++) {
            int sum = 0;
            for (int j = 0; j < ns.length(); j++) {
                sum += ns.charAt(j) - '0';
            }
            ns = String.valueOf(sum);
        }
        
        return Integer.parseInt(ns);
    }
}
