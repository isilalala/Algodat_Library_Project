package algoapi.lib;

public interface QueueADT {
    void add(Object obj);
    Object remove();
    Object getFront();
    boolean isEmpty();
}