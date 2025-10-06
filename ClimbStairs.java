/**
 * Climbing Stairs: number of ways to reach step n taking 1 or 2 steps.
 * Recurrence: f(n) = f(n-1) + f(n-2), f(0)=1, f(1)=1
 * Time O(n), Space O(1) iterative.
 */
class ClimbStairs {
    static int climb(int n) {
        if (n <= 1) return 1;
        int a = 1, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b; b = c;
        }
        return b;
    }
    public static void main(String[] args) {
        System.out.println(climb(5)); // 8
    }
}
