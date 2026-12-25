package algoapi.demo;

import algoapi.lib.Aplikasi;
import algoapi.lib.LibraryApiService;
import algoapi.lib.Queue;
import algoapi.lib.Stack;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Stack Dasar ===");
        Stack stack = new Stack();
        stack.push("Electrical");
        stack.push("Engineering");
        stack.push("Department");
        String str = (String) stack.top();
        System.out.println("top()  : " + str);
        System.out.println("pop()  : " + stack.pop());
        System.out.println("top()  : " + stack.top() + "  (setelah pop)");

        System.out.println("\n=== 2. Queue Dasar ===");
        Queue queue = new Queue();
        queue.add('a');
        queue.add('b');
        queue.add('c');
        System.out.println("getFront() : " + queue.getFront());
        System.out.println("remove()   : " + queue.remove());
        System.out.println("getFront() : " + queue.getFront() + "  (setelah remove)");

        System.out.println("\n=== 3. Cek Kurung ===");
        String[] tes = {"{x+(y-[a+b])}", "{x+(y-[a+b]}", "((a+b)"};
        for (String e : tes) {
            System.out.println(e + "  -> " + (Aplikasi.cekKurung(e) ? "SEIMBANG" : "TIDAK seimbang"));
        }

        System.out.println("\n=== 4. Infix ke Postfix ===");
        String[] infix = {"6 - (2 + 3) * 3", "6 + 2 / 3 * 3", "6 + 2 / 3 ^ 3"};
        for (String e : infix) {
            System.out.println(e + "  ->  " + Aplikasi.infixKePostfix(e));
        }

        System.out.println("\n=== 5. Hitung Postfix ===");
        String postfix = "6 2 3 + - 3 8 2 / + *";
        System.out.println(postfix + "  =  " + Aplikasi.hitungPostfix(postfix));

        System.out.println("\n=== 6. Cek Palindrom ===");
        String[] kata = {"katak", "kasur rusak", "stack"};
        for (String k : kata) {
            System.out.println(k + "  -> " + (Aplikasi.cekPalindrom(k) ? "PALINDROM" : "bukan palindrom"));
        }

        System.out.println("\n=== 7. LibraryApiService (Sort, Tree, Graph) ===");
        LibraryApiService api = new LibraryApiService();
        System.out.println(api.runSortOp("bubble", new int[]{5, 3, 8, 1, 2}));
        System.out.println(api.runTreeOp(List.of(50, 30, 70, 20, 40, 60, 80), 60));
        System.out.println(api.runGraphOp(
                false,
                List.of(new String[]{"A", "B"}, new String[]{"A", "C"}, new String[]{"B", "D"}),
                "A"
        ));
    }
}