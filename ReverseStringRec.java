/**
 * Reverse a string using recursion.
 * T(n)=O(n), S(n)=O(n) recursion stack.
 */
class ReverseStringRec {
    static String reverse(String s) {
        if (s.length() <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }
    public static void main(String[] args) {
        System.out.println(reverse("hello")); // olleh
    }
}
