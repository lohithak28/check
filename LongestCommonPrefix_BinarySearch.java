/**
 * Longest Common Prefix via binary search on prefix length.
 * T: O(S log M) where S is total chars, M is min string length.
 */
class LongestCommonPrefix_BinarySearch {
    static String lcp(String[] strs){
        if (strs==null || strs.length==0) return "";
        int lo=0, hi=minLen(strs);
        while(lo<hi){
            int mid = (lo+hi+1)/2;
            if (isCommon(strs, mid)) lo = mid; else hi = mid-1;
        }
        return strs[0].substring(0, lo);
    }
    static int minLen(String[] a){
        int m=Integer.MAX_VALUE;
        for(String s: a) m=Math.min(m, s.length());
        return m;
    }
    static boolean isCommon(String[] a, int len){
        String pref = a[0].substring(0, len);
        for(int i=1;i<a.length;i++)
            if(!a[i].startsWith(pref)) return false;
        return true;
    }
    public static void main(String[] args){
        String[] strs={"flower","flow","flight"};
        System.out.println(lcp(strs)); // "fl"
    }
}
