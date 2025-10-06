/**
 * Fibonacci numbers using recursion (top-down) and memoization alternative.
 * T(n) without memo: O(phi^n) ~ exponential. With memo / DP: O(n).
 * S(n) recursion depth: O(n).
 */
import java.util.*;
class FibRecursive {
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n-1) + fib(n-2);
    }
    static int fibMemo(int n, int[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemo(n-1, memo) + fibMemo(n-2, memo);
        return memo[n];
    }
    public static void main(String[] args) {
        int n = 10;
        System.out.print("Recursive: ");
        for (int i = 0; i < n; i++) System.out.print(fib(i) + " ");
        System.out.println();
        int[] memo = new int[n+1];
        Arrays.fill(memo, -1);
        System.out.print("Memoized:  ");
        for (int i = 0; i < n; i++) System.out.print(fibMemo(i, memo) + " ");
        System.out.println();
    }
}
