package algoapi.lib;

public class ArraySorter {

    public void mergeSort(int[] data, int left, int right) {
        if (left < right) {
            int middle = (left + right) / 2;

            mergeSort(data, left, middle);
            mergeSort(data, middle + 1, right);

            merge(data, left, middle, right);
        }
    }

    private void merge(int[] data, int left, int middle, int right) {
        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        int[] leftPart = new int[leftSize];
        int[] rightPart = new int[rightSize];

        for (int a = 0; a < leftSize; a++) leftPart[a] = data[left + a];
        for (int b = 0; b < rightSize; b++) rightPart[b] = data[middle + 1 + b];

        int i = 0, j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {
            if (leftPart[i] <= rightPart[j]) {
                data[k] = leftPart[i];
                i++;
            } else {
                data[k] = rightPart[j];
                j++;
            }
            k++;
        }
        while (i < leftSize) { data[k] = leftPart[i]; i++; k++; }
        while (j < rightSize) { data[k] = rightPart[j]; j++; k++; }
    }

    public void quickSort(int[] data, int lb, int ub) {
        if (lb < ub) {
            int pivotIndex = partition(data, lb, ub);
            quickSort(data, lb, pivotIndex - 1);
            quickSort(data, pivotIndex + 1, ub);
        }
    }

    private int partition(int[] data, int lb, int ub) {
        int pivot = data[lb];
        int findBigger = lb + 1;
        int findSmaller = ub;

        while (true) {
            while (findBigger <= findSmaller && data[findBigger] <= pivot) findBigger++;
            while (findBigger <= findSmaller && data[findSmaller] > pivot) findSmaller--;

            if (findBigger > findSmaller) break;
            swapArray(data, findBigger, findSmaller);
        }
        swapArray(data, lb, findSmaller);
        return findSmaller;
    }

    private void swapArray(int[] data, int x, int y) {
        int temp = data[x];
        data[x] = data[y];
        data[y] = temp;
    }
}