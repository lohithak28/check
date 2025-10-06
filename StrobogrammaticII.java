/**
 * Strobogrammatic Number II: generate all n-digit strobogrammatic numbers.
 * Pairs: (0,0), (1,1), (6,9), (8,8), (9,6)
 * Backtracking from ends to middle.
 */
import java.util.*;
class StrobogrammaticII {
    static List<String> findStrobogrammatic(int n) {
        List<String> res = new ArrayList<>();
        char[] cur = new char[n];
        char[][] pairs = {{'0','0'},{'1','1'},{'6','9'},{'8','8'},{'9','6'}};
        dfs(0, n-1, cur, res, pairs);
        return res;
    }
    static void dfs(int l, int r, char[] cur, List<String> res, char[][] pairs) {
        if (l > r) { res.add(new String(cur)); return; }
        for (char[] p : pairs) {
            if (l==0 && cur.length>1 && p[0]=='0') continue; // no leading zero
            if (l==r && (p[0] != p[1] || (p[0]=='6'||p[0]=='9'))) continue; // middle must mirror to itself
            cur[l]=p[0]; cur[r]=p[1];
            dfs(l+1, r-1, cur, res, pairs);
        }
    }
    public static void main(String[] args) {
        System.out.println(findStrobogrammatic(2));
        System.out.println(findStrobogrammatic(3));
    }
}
