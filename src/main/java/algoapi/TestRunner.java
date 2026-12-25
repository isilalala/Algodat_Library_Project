package algoapi;

import algoapi.lib.*;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class TestRunner {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, Object expected, Object actual) {
        if (Objects.equals(expected, actual)) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name + " | expected " + expected + " but got " + actual);
        }
    }

    private static void checkThrows(String name, Runnable action) {
        try {
            action.run();
            check(name, "exception", "no exception");
        } catch (RuntimeException e) {
            check(name, "exception", "exception");
        }
    }

    public static void main(String[] args) {
        // Linked list
        MyList list = new MyList();
        check("list starts empty", true, list.isEmpty());
        list.addValue(1);
        list.addValue(2);
        check("list size", 2, list.size());
        check("list order", List.of(1, 2), list.toList());

        // Stack
        Stack stack = new Stack();
        stack.push("A");
        stack.push("B");
        check("stack top", "B", stack.top());
        check("stack pop is LIFO", "B", stack.pop());
        stack.pop();
        check("stack empty after pops", true, stack.isEmpty());
        checkThrows("pop on empty stack", stack::pop);

        // Queue
        Queue queue = new Queue();
        queue.add("A");
        queue.add("B");
        check("queue remove is FIFO", "A", queue.remove());
        check("queue front", "B", queue.getFront());
        queue.remove();
        checkThrows("remove on empty queue", queue::remove);

        // Stack and queue applications
        check("balanced brackets", true, Aplikasi.cekKurung("{x+(y-[a+b])}"));
        check("unbalanced brackets", false, Aplikasi.cekKurung("((a+b)"));
        check("infix to postfix", "6 2 3 + 3 * -", Aplikasi.infixKePostfix("6 - (2 + 3) * 3"));
        check("evaluate postfix", 7, Aplikasi.hitungPostfix("6 2 3 + - 3 8 2 / + *"));
        check("palindrome", true, Aplikasi.cekPalindrom("kasur rusak"));
        check("not palindrome", false, Aplikasi.cekPalindrom("stack"));

        // Sorting: normal, duplicate, reversed, empty
        LibraryApiService api = new LibraryApiService();
        for (String algo : new String[]{"bubble", "selection", "insertion", "shell", "merge", "quick"}) {
            check(algo + " sort", List.of(1, 2, 3, 5, 8),
                    api.runSortOp(algo, new int[]{5, 3, 8, 1, 2}).get("result"));
            check(algo + " sort duplicates", List.of(1, 2, 2, 3),
                    api.runSortOp(algo, new int[]{2, 3, 1, 2}).get("result"));
            check(algo + " sort reversed", List.of(1, 2, 3, 4),
                    api.runSortOp(algo, new int[]{4, 3, 2, 1}).get("result"));
            check(algo + " sort empty", List.of(),
                    api.runSortOp(algo, new int[]{}).get("result"));
        }
        checkThrows("unknown sort name", () -> api.runSortOp("abc", new int[]{1}));

        // Binary Search Tree
        BinarySearchTree tree = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 30}) tree.insert(v);
        check("tree finds value", true, tree.search(70));
        check("tree missing value", false, tree.search(99));
        check("inorder sorted, no duplicates", List.of(30, 50, 70), tree.inorder());

        // Graph
        Map<String, Object> g = api.runGraphOp(false,
                List.of(new String[]{"A", "B"}, new String[]{"A", "C"}, new String[]{"B", "D"}), "A");
        check("graph BFS", List.of("A", "B", "C", "D"), g.get("bfs"));
        check("graph DFS", List.of("A", "B", "D", "C"), g.get("dfs"));
        check("BFS unknown start", List.of(), new Graph(false).bfs("Z"));

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
        if (failed > 0) System.exit(1);
    }
}
