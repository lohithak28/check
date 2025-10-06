/**
 * Smallest Common Element in All Rows of a row-sorted matrix.
 * Approach: count occurrences using binary search in each row for candidate elements from the first row.
 * T: O(C * R * log C) where C=cols, R=rows.
 */
import java.util.*;
class SmallestCommonElementAllRows {
    static int binarySearch(int[] row, int target){
        int l=0, r=row.length-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if(row[m]==target) return m;
            if(row[m]<target) l=m+1; else r=m-1;
        }
        return -1;
    }
    static int smallestCommonElement(int[][] mat){
        int R=mat.length, C=mat[0].length;
        for(int c=0;c<C;c++){
            int candidate = mat[0][c];
            boolean ok = true;
            for(int r=1;r<R;r++){
                if(binarySearch(mat[r], candidate)==-1){ ok=false; break; }
            }
            if(ok) return candidate;
        }
        return -1;
    }
    public static void main(String[] args){
        int[][] mat={{1,2,3,4,5},{2,4,5,8,10},{3,5,7,9,11},{1,3,5,7,9}};
        System.out.println(smallestCommonElement(mat)); // 5
    }
}
