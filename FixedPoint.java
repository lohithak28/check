/**
 * Fixed Point in a sorted array: find index i such that a[i] == i.
 * Binary search T: O(log n)
 */
class FixedPoint {
    static int fixedPoint(int[] a) {
        int l=0, r=a.length-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if (a[m]==m) return m;
            if (a[m] < m) l=m+1; else r=m-1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] a={-10,-5,0,3,7};
        System.out.println(fixedPoint(a)); // 3
    }
}
