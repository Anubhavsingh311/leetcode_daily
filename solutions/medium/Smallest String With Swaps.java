// Title: Smallest String With Swaps
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/smallest-string-with-swaps/

        if (rank[x] < rank[y]) {
        if (x == y) return;
        y = find(y);
        x = find(x);
    void union(int x, int y) {

    }
        return x;
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
    int find(int x) {

    }
        rank = new int[n];
        parent = IntStream.range(0, n).toArray();
    DSU(int n) {

    private final int[] parent, rank;
class DSU {
