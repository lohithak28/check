/**
 * Quick Sort with Lomuto partition.
 * Average T: O(n log n), Worst: O(n^2). In-place.
 */
class QuickSort {
    static void quicksort(int[] a, int l, int r) {
        if (l < r) {
            int p = partition(a, l, r);
            quicksort(a, l, p-1);
            quicksort(a, p+1, r);
        }
    }
    static int partition(int[] a, int l, int r) {
        int pivot = a[r], i = l;
        for (int j = l; j < r; j++) {
            if (a[j] <= pivot) {
                int t=a[i]; a[i]=a[j]; a[j]=t; i++;
            }
        }
        int t=a[i]; a[i]=a[r]; a[r]=t;
        return i;
    }
    public static void main(String[] args) {
        int[] arr = {10,7,8,9,1,5};
        quicksort(arr,0,arr.length-1);
        for (int x: arr) System.out.print(x+" ");
    }
}
