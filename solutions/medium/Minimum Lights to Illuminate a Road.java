// Title: Minimum Lights to Illuminate a Road
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

                diff[Math.max(0, i - v)] += 1;

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {

    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
class Solution {
