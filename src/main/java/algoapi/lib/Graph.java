package algoapi.lib;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Graph {
    private final boolean directed;
    private final Map<String, List<String>> adj = new LinkedHashMap<>();

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(String v) {
        adj.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);
        adj.get(from).add(to);
        if (!directed) {
            adj.get(to).add(from);
        }
    }

    public Map<String, List<String>> getAdjacencyList() {
        return adj;
    }

    public List<String> bfs(String start) {
        List<String> order = new ArrayList<>();
        if (!adj.containsKey(start)) return order;

        Set<String> visited = new HashSet<>();
        LinkedList<String> q = new LinkedList<>();
        visited.add(start);
        q.add(start);

        while (!q.isEmpty()) {
            String curr = q.poll();
            order.add(curr);
            for (String neighbor : adj.getOrDefault(curr, List.of())) {
                if (visited.add(neighbor)) {
                    q.add(neighbor);
                }
            }
        }
        return order;
    }

    public List<String> dfs(String start) {
        List<String> order = new ArrayList<>();
        if (!adj.containsKey(start)) return order;
        dfsRec(start, new HashSet<>(), order);
        return order;
    }

    private void dfsRec(String curr, Set<String> visited, List<String> order) {
        visited.add(curr);
        order.add(curr);
        for (String neighbor : adj.getOrDefault(curr, List.of())) {
            if (!visited.contains(neighbor)) {
                dfsRec(neighbor, visited, order);
            }
        }
    }
}