
import java.util.*;

class Solution {

    int[] parent;

    // Find the parent of a node
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Join two groups
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px != py) {
            parent[px] = py;
        }
    }

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        // Initially every index is its own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Store characters of each connected group
        Map<Integer, PriorityQueue<Character>> map =
                new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Build smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            char smallest = map.get(root).poll();

            result.append(smallest);
        }

        return result.toString();
    }
}
