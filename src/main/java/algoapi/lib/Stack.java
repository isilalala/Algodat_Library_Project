package algoapi.lib;

import java.util.ArrayList;
import java.util.List;

class ListNode {
    Object data;
    ListNode next;

    ListNode(Object data) {
        this.data = data;
        this.next = null;
    }
}

public class Stack implements StackADT {
    private ListNode top;

    public Stack() {
        top = null;
    }

    public void push(Object obj) {
        ListNode baru = new ListNode(obj);
        baru.next = top;
        top = baru;
    }

    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack kosong!");
        }
        Object data = top.data;
        top = top.next;
        return data;
    }

    public Object top() {
        if (isEmpty()) {
            throw new RuntimeException("Stack kosong!");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public List<Object> toListTopToBottom() {
        List<Object> out = new ArrayList<>();
        ListNode curr = top;
        while (curr != null) {
            out.add(curr.data);
            curr = curr.next;
        }
        return out;
    }
}