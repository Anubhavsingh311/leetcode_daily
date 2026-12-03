// Title: Sort Items by Groups Respecting Dependencies
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/

            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>(groupCount);
        for (int g = 0; g < groupCount; g++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int pos = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[pos++] = item;
            }
        }

        return ans;
    }
}
