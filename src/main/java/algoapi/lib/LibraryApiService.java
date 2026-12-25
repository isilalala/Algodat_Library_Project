package algoapi.lib;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryApiService {

    public Map<String, Object> runLinkedListOp(String op, List<Integer> initial, Integer value) {
        MyList list = new MyList();
        if (initial != null) initial.forEach(list::addValue);
        if ("add".equalsIgnoreCase(op) && value != null) list.addValue(value);

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "linked_list");
        res.put("size", list.size());
        res.put("isEmpty", list.isEmpty());
        res.put("elements", list.toList());
        return res;
    }

    public Map<String, Object> runStackOp(String op, List<Object> initial, Object value) {
        Stack s = new Stack();
        if (initial != null) initial.forEach(s::push);

        Object popped = null;
        if ("push".equalsIgnoreCase(op) && value != null) s.push(value);
        if ("pop".equalsIgnoreCase(op) && !s.isEmpty()) popped = s.pop();

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "stack");
        res.put("popped", popped);
        res.put("top", s.isEmpty() ? null : s.top());
        res.put("elementsTopToBottom", s.toListTopToBottom());
        return res;
    }

    public Map<String, Object> runQueueOp(String op, List<Object> initial, Object value) {
        Queue q = new Queue();
        if (initial != null) initial.forEach(q::add);

        Object removed = null;
        if ("enqueue".equalsIgnoreCase(op) && value != null) q.add(value);
        if ("dequeue".equalsIgnoreCase(op) && !q.isEmpty()) removed = q.remove();

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "queue");
        res.put("removed", removed);
        res.put("front", q.isEmpty() ? null : q.getFront());
        res.put("elementsFrontToBack", q.toListFrontToBack());
        return res;
    }

    public Map<String, Object> runSortOp(String algorithm, int[] data) {
        int[] copy = data == null ? new int[0] : data.clone();
        String algo = algorithm == null ? "bubble" : algorithm.toLowerCase();

        MyList list = new MyList();
        for (int v : copy) list.addValue(v);
        Sorter sorter = new Sorter(list);
        ArraySorter arraySorter = new ArraySorter();

        switch (algo) {
            case "bubble":
                sorter.bubbleSort();
                break;
            case "selection":
                sorter.selectionSort();
                break;
            case "insertion":
                sorter.insertionSort();
                break;
            case "shell":
                sorter.shellSort();
                break;
            case "merge":
                if (copy.length > 0) arraySorter.mergeSort(copy, 0, copy.length - 1);
                break;
            case "quick":
                if (copy.length > 0) arraySorter.quickSort(copy, 0, copy.length - 1);
                break;
            default:
                throw new IllegalArgumentException("Algoritma sort tidak dikenal: " + algorithm);
        }

        List<Integer> result = (algo.equals("merge") || algo.equals("quick"))
                ? Arrays.stream(copy).boxed().toList()
                : sorter.toIntList();

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "sort");
        res.put("algorithm", algo);
        res.put("result", result);
        return res;
    }

    public Map<String, Object> runTreeOp(List<Integer> values, Integer searchTarget) {
        BinarySearchTree bst = new BinarySearchTree();
        if (values != null) values.forEach(bst::insert);

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "bst");
        res.put("found", searchTarget != null ? bst.search(searchTarget) : null);
        res.put("preorder", bst.preorder());
        res.put("inorder", bst.inorder());
        res.put("postorder", bst.postorder());
        res.put("levelOrder", bst.levelOrder());
        return res;
    }

    public Map<String, Object> runGraphOp(boolean directed, List<String[]> edges, String start) {
        Graph graph = new Graph(directed);
        if (edges != null) {
            for (String[] edge : edges) {
                if (edge != null && edge.length >= 2) {
                    graph.addEdge(edge[0], edge[1]);
                }
            }
        }

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("structure", "graph");
        res.put("directed", directed);
        res.put("adjacencyList", graph.getAdjacencyList());
        res.put("bfs", start != null ? graph.bfs(start) : List.of());
        res.put("dfs", start != null ? graph.dfs(start) : List.of());
        return res;
    }
}