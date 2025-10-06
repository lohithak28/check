/**
 * Happy Number: use Floyd cycle detection on sum-of-squares sequence.
 * T: O(log n) per step, number of steps small; S: O(1)
 */
class HappyNumber {
    static int sumSq(int n) {
        int sum = 0;
        while (n > 0) { int d = n % 10; sum += d*d; n /= 10; }
        return sum;
    }
    static boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = sumSq(slow);
            fast = sumSq(sumSq(fast));
        } while (slow != fast);
        return slow == 1;
    }
    public static void main(String[] args) {
        System.out.println(isHappy(19)); // true
        System.out.println(isHappy(2));  // false
    }
}
