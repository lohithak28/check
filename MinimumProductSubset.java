/**
 * Minimum product subset of an array (non-empty subset).
 * Greedy logic:
 *  - If all zeros -> 0.
 *  - If no negative and at least one zero -> 0.
 *  - Multiply all non-zero numbers; if count of negatives is odd, divide by the largest (closest to 0) negative.
 * T: O(n)
 */
import java.util.*;
import java.math.BigInteger;
class MinimumProductSubset {
    static BigInteger minProduct(int[] a) {
        int negCount=0, zeroCount=0, maxNeg=Integer.MIN_VALUE;
        BigInteger prod = BigInteger.ONE;
        for(int x: a){
            if (x==0) { zeroCount++; continue; }
            if (x<0) { negCount++; if (x>maxNeg) maxNeg = x; }
            prod = prod.multiply(BigInteger.valueOf(x));
        }
        if (zeroCount==a.length) return BigInteger.ZERO;
        if (negCount==0) {
            // no negative numbers
            if (zeroCount>0) return BigInteger.ZERO; // take subset {0}
            // all positives: take the smallest positive alone
            int minPos = Integer.MAX_VALUE; for(int x: a) if (x>0 && x<minPos) minPos=x;
            return BigInteger.valueOf(minPos);
        }
        if (negCount%2==1) {
            // product already minimal (negative), good
            return prod;
        } else {
            // even negatives -> product positive; remove the negative with largest value (closest to 0)
            return prod.divide(BigInteger.valueOf(maxNeg));
        }
    }
    public static void main(String[] args){
        int[] a = {-1, -1, -2, 4, 3};
        System.out.println(minProduct(a)); // -24
    }
}
