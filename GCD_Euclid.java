/**
 * GCD using Euclid's algorithm.
 * Time: O(log min(a,b))
 */
class GCD_Euclid {
    static int gcd(int a, int b) {
        if (b == 0) return Math.abs(a);
        return gcd(b, a % b);
    }
    public static void main(String[] args) {
        System.out.println(gcd(48,18)); // 6
    }
}
