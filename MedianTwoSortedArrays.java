/**
 * Median of Two Sorted Arrays (LeetCode 4) – O(log(min(m,n)))
 * Binary search partition on the smaller array.
 */
class MedianTwoSortedArrays {
    static double findMedianSortedArrays(int[] A, int[] B) {
        if (A.length > B.length) return findMedianSortedArrays(B, A);
        int m=A.length, n=B.length, totalLeft = (m+n+1)/2;
        int lo=0, hi=m;
        while (lo<=hi) {
            int i = (lo+hi)/2;        // cut in A
            int j = totalLeft - i;    // cut in B
            int Aleft = (i==0)? Integer.MIN_VALUE : A[i-1];
            int Aright= (i==m)? Integer.MAX_VALUE : A[i];
            int Bleft = (j==0)? Integer.MIN_VALUE : B[j-1];
            int Bright= (j==n)? Integer.MAX_VALUE : B[j];
            if (Aleft <= Bright && Bleft <= Aright) {
                if ((m+n)%2==0) return (Math.max(Aleft,Bleft)+Math.min(Aright,Bright))/2.0;
                else return Math.max(Aleft,Bleft);
            } else if (Aleft > Bright) hi = i-1;
            else lo = i+1;
        }
        throw new IllegalArgumentException("Invalid input");
    }
    public static void main(String[] args) {
        int[] a={1,3}, b={2};
        System.out.println(findMedianSortedArrays(a,b)); // 2.0
    }
}
