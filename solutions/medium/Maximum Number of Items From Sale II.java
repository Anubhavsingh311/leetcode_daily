// Title: Maximum Number of Items From Sale II
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/

        List<Item> worth = Arrays.stream(items).filter(item -> item[1] < 2 * 
        cheapest)
                .map(item -> new Item(item[1], item[0])).toList();
        Arrays.fill(deals, -1);

        for (int[] item : items) have[item[0]]++;
        int[] have = new int[n + 1], deals = new int[n + 1];
        ();
        int cheapest = Arrays.stream(items).mapToInt(item -> item[1]).min().getAsInt
        int n = items.length;
    public int maximumSaleItems(int[][] items, int budget) {

    }
        }
    record Item(int price, int factor) implements Comparable<Item> {
        public int compareTo(Item other) {
            return Integer.compare(price, other.price);
class Solution {
