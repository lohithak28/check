/**
 * Majority Element via Divide & Conquer.
 * T: O(n log n), S: O(log n) recursion.
 */
class MajorityElementDAC {
    static int majority(int[] a, int l, int r) {
        if (l==r) return a[l];
        int m = (l+r)/2;
        int left = majority(a,l,m);
        int right = majority(a,m+1,r);
        if (left==right) return left;
        return (count(a,left,l,r) > count(a,right,l,r)) ? left : right;
    }
    static int count(int[] a, int v, int l, int r) {
        int c=0; for (int i=l;i<=r;i++) if (a[i]==v) c++; return c;
    }
    public static void main(String[] args) {
        int[] arr={2,2,1,1,1,2,2};
        System.out.println(majority(arr,0,arr.length-1)); // 2
    }
}
