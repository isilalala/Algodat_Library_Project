package algoapi.lib;

public interface StackADT {
    void push(Object obj);
    Object pop();
    Object top();
    boolean isEmpty();
}