package algoapi.lib;

import java.util.ArrayList;
import java.util.List;

public class Queue implements QueueADT {
    private ListNode front;
    private ListNode end;

    public Queue() {
        front = null;
        end = null;
    }

    public void add(Object obj) {
        ListNode baru = new ListNode(obj);
        if (isEmpty()) {
            front = baru;
            end = baru;
        } else {
            end.next = baru;
            end = baru;
        }
    }

    public Object remove() {
        if (isEmpty()) {
            throw new RuntimeException("Queue kosong!");
        }
        Object data = front.data;
        front = front.next;
        if (front == null) {
            end = null;
        }
        return data;
    }

    public Object getFront() {
        if (isEmpty()) {
            throw new RuntimeException("Queue kosong!");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public List<Object> toListFrontToBack() {
        List<Object> out = new ArrayList<>();
        ListNode curr = front;
        while (curr != null) {
            out.add(curr.data);
            curr = curr.next;
        }
        return out;
    }
}