package algoapi.lib;

import java.util.ArrayList;
import java.util.List;

public class MyList implements ListADT {
    private Node head;

    public Node getHead() { return head; }
    public void setHead(Node head) { this.head = head; }
    public boolean isEmpty() { return head == null; }

    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }

    public void add(Node newNode) {
        if (isEmpty()) {
            head = newNode;
        } else {
            Node last = head;
            while (last.getNext() != null) last = last.getNext();
            last.setNext(newNode);
        }
    }

    public void addValue(int value) {
        Node node = new Node();
        node.setElement(value);
        add(node);
    }

    public List<Object> toList() {
        List<Object> out = new ArrayList<>();
        Node current = head;
        while (current != null) {
            out.add(current.getElement());
            current = current.getNext();
        }
        return out;
    }
}