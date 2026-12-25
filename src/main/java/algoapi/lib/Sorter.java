package algoapi.lib;

import java.util.ArrayList;
import java.util.List;

public class Sorter {
    private MyList list;

    public Sorter(MyList list) { this.list = list; }
    public MyList getList() { return list; }

    private boolean compare(Node a, Node b) {
        int valueA = (int) a.getElement();
        int valueB = (int) b.getElement();
        return valueA > valueB;
    }

    private void swap(Node a, Node b) {
        Object temp = a.getElement();
        a.setElement(b.getElement());
        b.setElement(temp);
    }

    public List<Integer> toIntList() {
        List<Integer> out = new ArrayList<>();
        Node current = list.getHead();
        while (current != null) {
            out.add((int) current.getElement());
            current = current.getNext();
        }
        return out;
    }

    public void print() { print(this.list); }

    public void print(MyList target) {
        Node current = target.getHead();
        StringBuilder sb = new StringBuilder();
        while (current != null) {
            sb.append(current.getElement()).append(" ");
            current = current.getNext();
        }
        System.out.println(sb.toString().trim());
    }

    public void bubbleSort() {
        int n = list.size();
        int i;
        boolean isSorted = false;
        while (n > 0 && !isSorted) {
            Node current = list.getHead();
            i = 1;
            isSorted = true;
            while (i < n) {
                if (compare(current, current.getNext())) {
                    swap(current, current.getNext());
                    isSorted = false;
                }
                current = current.getNext();
                i++;
            }
            print();
            n--;
        }
    }

    public void selectionSort() {
        if (list.isEmpty()) return;
        Node current = list.getHead();
        while (current.getNext() != null) {
            Node walker = current;
            Node smallest = current;
            while (walker.getNext() != null) {
                walker = walker.getNext();
                if (compare(smallest, walker)) smallest = walker;
            }
            swap(current, smallest);
            print();
            current = current.getNext();
        }
    }

    public MyList insertionSort() {
        MyList sortedList = new MyList();
        while (list.getHead() != null) {
            Node node = new Node();
            node.setElement(list.getHead().getElement());
            list.setHead(list.getHead().getNext());
            sortedList = insertToSortedList(sortedList, node);
            print(sortedList);
        }
        this.list = sortedList;
        return this.list;
    }

    private MyList insertToSortedList(MyList sortedList, Node newNode) {
        if (sortedList.isEmpty()) {
            sortedList.add(newNode);
            return sortedList;
        }
        Node current = sortedList.getHead();
        if (compare(current, newNode)) {
            newNode.setNext(current);
            sortedList.setHead(newNode);
        } else {
            boolean shouldAppend = true;
            while (current.getNext() != null && shouldAppend) {
                Node nextNode = current.getNext();
                if (compare(nextNode, newNode)) {
                    newNode.setNext(nextNode);
                    current.setNext(newNode);
                    shouldAppend = false;
                } else {
                    current = nextNode;
                }
            }
            if (shouldAppend) current.setNext(newNode);
        }
        return sortedList;
    }

    public void shellSort() {
        int n = list.size();
        int gap = n / 2;
        while (gap >= 1) {
            boolean hasSwapped = true;
            while (hasSwapped) {
                hasSwapped = false;
                Node current = list.getHead();
                Node gapNode = getNodeAtGap(current, gap);
                while (gapNode != null) {
                    if (compare(current, gapNode)) {
                        swap(current, gapNode);
                        hasSwapped = true;
                    }
                    current = current.getNext();
                    gapNode = getNodeAtGap(current, gap);
                }
            }
            System.out.print("gap " + gap + " : ");
            print();
            gap /= 2;
        }
    }

    private Node getNodeAtGap(Node start, int gap) {
        Node result = start;
        int step = 0;
        while (step < gap && result != null) {
            result = result.getNext();
            step++;
        }
        return result;
    }
}