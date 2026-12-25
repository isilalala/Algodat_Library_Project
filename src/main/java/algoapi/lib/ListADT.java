package algoapi.lib;

import java.util.List;

public interface ListADT {
    void addValue(int value);
    int size();
    boolean isEmpty();
    List<Object> toList();
}