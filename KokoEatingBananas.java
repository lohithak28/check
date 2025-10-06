/**
 * Koko Eating Bananas: binary search on speed k.
 * T: O(n log max(piles))
 */
class KokoEatingBananas {
    static int minEatingSpeed(int[] piles, int h){
        int lo=1, hi=0;
        for(int p: piles) hi = Math.max(hi, p);
        while(lo<hi){
            int mid = lo + (hi-lo)/2;
            if (can(piles, h, mid)) hi=mid; else lo=mid+1;
        }
        return lo;
    }
    static boolean can(int[] piles, int h, int k){
        long time=0;
        for(int p: piles) {
            time += (p + k - 1) / k; // ceil(p/k)
            if (time > h) return false;
        }
        return time <= h;
    }
    public static void main(String[] args){
        int[] piles={3,6,7,11};
        System.out.println(minEatingSpeed(piles,8)); // 4
    }
}
