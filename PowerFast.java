/**
 * Fast power: compute x^n in O(log n) using exponentiation by squaring.
 * Handles negative n.
 */
class PowerFast {
    static double pow(double x, int n) {
        if (n==0) return 1.0;
        if (n<0) return 1.0 / pow(x, -n);
        double half = pow(x, n/2);
        if (n%2==0) return half*half;
        return half*half*x;
    }
    public static void main(String[] args) {
        System.out.println(pow(2,10)); // 1024.0
        System.out.println(pow(2,-3)); // 0.125
    }
}
